package com.aadil.redis.cachedemo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadil.redis.cachedemo.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByEmail(String email);

    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByEmail(String email);
}