package com.aadil.redis.cachedemo.dto;

import java.time.LocalDateTime;

import com.aadil.redis.cachedemo.enums.AccountType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponseDTO {

    private Long id;
    private String name;
    private String email;
    private Double balance;
    private String accountNumber;
    private AccountType accountType;
    private String mobileNumber;
    private String address;
    private Boolean active;
    private LocalDateTime createdAt;
}