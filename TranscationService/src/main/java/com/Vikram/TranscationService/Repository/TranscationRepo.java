package com.Vikram.TranscationService.Repository;

import com.Vikram.TranscationService.Entity.TranscationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TranscationRepo extends JpaRepository<TranscationRecord, Long> {
    List<TranscationRecord> findByFromAccountNumber(String accountNumber);

    List<TranscationRecord> findByToAccountNumber(String accountNumber);
}
