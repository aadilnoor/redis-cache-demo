package com.aadil.redis.cachedemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aadil.redis.cachedemo.dto.AccountRequestDTO;
import com.aadil.redis.cachedemo.dto.AccountResponseDTO;
import com.aadil.redis.cachedemo.dto.validation.OnCreate;
import com.aadil.redis.cachedemo.dto.validation.OnUpdate;
import com.aadil.redis.cachedemo.service.AccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Tag(name = "Account APIs", description = "Operations related to accounts")
public class AccountController {

    private final AccountService service;

    @Operation(summary = "Create Account")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account created"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<AccountResponseDTO> create(
            @Validated(OnCreate.class) @RequestBody AccountRequestDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @Operation(summary = "Get Account by ID")
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(summary = "Update Account (Full)")
    @PutMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> update(
            @PathVariable Long id,
            @Validated(OnCreate.class) @RequestBody AccountRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @Operation(summary = "Patch Account (Partial Update)")
    @PatchMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> patchUpdate(
            @PathVariable Long id,
            @Validated(OnUpdate.class) @RequestBody AccountRequestDTO dto) {
        return ResponseEntity.ok(service.patchUpdate(id, dto));
    }

    @Operation(summary = "Delete Account")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted");
    }
}