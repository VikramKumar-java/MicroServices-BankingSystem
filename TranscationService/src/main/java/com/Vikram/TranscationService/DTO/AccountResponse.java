package com.Vikram.TranscationService.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
public class AccountResponse {

    private Long accountId;

    private String accountHolderName;

    private String accountNumber;

    private BigDecimal balance;
}
