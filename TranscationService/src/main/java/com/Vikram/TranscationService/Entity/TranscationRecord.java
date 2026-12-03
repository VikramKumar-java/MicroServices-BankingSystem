package com.Vikram.TranscationService.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transcations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TranscationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transcationId;

    private String fromAccountNumber;

    private String toAccountNumber;

    private BigDecimal amount;

    private String transcationType;

    private String status;

    private LocalDateTime trascationDate;
}
