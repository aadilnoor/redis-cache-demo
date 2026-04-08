package com.aadil.redis.cachedemo.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.aadil.redis.cachedemo.dto.AccountRequestDTO;
import com.aadil.redis.cachedemo.dto.AccountResponseDTO;
import com.aadil.redis.cachedemo.entity.Account;

@Mapper(
	    componentModel = "spring",
	    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
	)
public interface AccountMapper {

    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "true")
    Account toEntity(AccountRequestDTO dto);

    
    AccountResponseDTO toDTO(Account account);
    

    // PATCH UPDATE
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAccountFromDto(AccountRequestDTO dto, @MappingTarget Account entity);
}