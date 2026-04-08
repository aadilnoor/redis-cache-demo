package com.aadil.redis.cachedemo.dto;

import com.aadil.redis.cachedemo.enums.AccountType;
import com.aadil.redis.cachedemo.dto.validation.*;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotBlank(message = "Name is required", groups = OnCreate.class)
    private String name;

    @Email(message = "Invalid email format", groups = {OnCreate.class, OnUpdate.class})
    @NotBlank(message = "Email is required", groups = OnCreate.class)
    private String email;

    @NotNull(message = "Balance is required", groups = OnCreate.class)
    @PositiveOrZero(message = "Balance must be >= 0", groups = {OnCreate.class, OnUpdate.class})
    private Double balance;

    @NotBlank(message = "Account number is required", groups = OnCreate.class)
    private String accountNumber;

    @NotNull(message = "Account type is required", groups = OnCreate.class)
    private AccountType accountType;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits",
             groups = {OnCreate.class, OnUpdate.class})
    private String mobileNumber;

    private String address;
}