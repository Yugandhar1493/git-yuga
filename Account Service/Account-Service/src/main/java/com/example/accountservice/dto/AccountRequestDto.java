package com.example.accountservice.dto;

import lombok.Data;

@Data
public class AccountRequestDto {

    private Long userId;
    private String accountType;
    private Double balance;
}
