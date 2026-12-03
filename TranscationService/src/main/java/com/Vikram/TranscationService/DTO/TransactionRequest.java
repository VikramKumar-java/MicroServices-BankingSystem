package com.Vikram.TranscationService.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class TransactionRequest {

    private String fromAccountNumber;

    private String toAccountNumber;

    private BigDecimal amount;
}
