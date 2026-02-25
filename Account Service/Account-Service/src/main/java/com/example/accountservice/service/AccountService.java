package com.example.accountservice.service;

import com.example.accountservice.dto.AccountRequestDto;
import com.example.accountservice.dto.AccountResponseDto;
import com.example.accountservice.entity.Account;
import com.example.accountservice.repository.AccountRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountResponseDto createAccount(@Valid AccountRequestDto dto) {

        Account account = new Account();
        account.setUserId(dto.getUserId());
        account.setAccountType(dto.getAccountType());
        account.setBalance(dto.getBalance());

        // Generate account number
        account.setAccountNumber(generateAccountNumber());

        Account saved = accountRepository.save(account);

        return mapToDto(saved);
    }

    public List<AccountResponseDto> getAccountsByUserId(Long userId) {

        return accountRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private AccountResponseDto mapToDto(Account account) {
        AccountResponseDto dto = new AccountResponseDto();
        dto.setAccountId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setAccountType(account.getAccountType());
        dto.setBalance(account.getBalance());
        return dto;
    }

    private String generateAccountNumber() {
        return "AC" + System.currentTimeMillis();
    }
}

