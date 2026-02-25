package com.example.accountservice.dto;

import lombok.Data;

@Data
public class AccountResponseDto {

    private Long accountId;
    private String accountNumber;
    private String accountType;
    private Double balance;
}


