package com.aadil.redis.cachedemo.service;

import com.aadil.redis.cachedemo.dto.*;

public interface AccountService {

    AccountResponseDTO create(AccountRequestDTO dto);

    AccountResponseDTO getById(Long id);

    AccountResponseDTO update(Long id, AccountRequestDTO dto);

    void delete(Long id);

	AccountResponseDTO patchUpdate(Long id, AccountRequestDTO dto);
}