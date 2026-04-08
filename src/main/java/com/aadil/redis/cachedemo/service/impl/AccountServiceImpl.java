package com.aadil.redis.cachedemo.service.impl;

import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.aadil.redis.cachedemo.dto.*;
import com.aadil.redis.cachedemo.entity.Account;
import com.aadil.redis.cachedemo.exception.ResourceNotFoundException;
import com.aadil.redis.cachedemo.mapper.AccountMapper;
import com.aadil.redis.cachedemo.repository.AccountRepository;
import com.aadil.redis.cachedemo.service.AccountService;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;
    private final AccountMapper mapper;

    
    @Override
    public AccountResponseDTO create(AccountRequestDTO dto) {
        Account account = mapper.toEntity(dto);
        Account saved = repository.save(account);
        return mapper.toDTO(saved);
    }

    // READ (CACHE)
    @Override
    @Cacheable(value = "accounts", key = "#id", unless = "#result == null")
    public AccountResponseDTO getById(Long id) {
        log.info("Fetching from DB...");
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return mapper.toDTO(account);
    }

    
    @Override
    @CachePut(value = "accounts", key = "#result.id")
    public AccountResponseDTO update(Long id, AccountRequestDTO dto) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        account.setName(dto.getName());
        account.setEmail(dto.getEmail());
        account.setBalance(dto.getBalance());
        account.setAccountType(dto.getAccountType());
        account.setMobileNumber(dto.getMobileNumber());
        account.setAddress(dto.getAddress());

        Account updated = repository.save(account);
        return mapper.toDTO(updated);
    }

    @Override
    @CachePut(value = "accounts", key = "#result.id")
    public AccountResponseDTO patchUpdate(Long id, AccountRequestDTO dto) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        mapper.updateAccountFromDto(dto, account);

        Account updated = repository.save(account);
        return mapper.toDTO(updated);
    }
    
    @Override
    @CacheEvict(value = "accounts", key = "#id")
    public void delete(Long id) {
        repository.deleteById(id);
    }
}