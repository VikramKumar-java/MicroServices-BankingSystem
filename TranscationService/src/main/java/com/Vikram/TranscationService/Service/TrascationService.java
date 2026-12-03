package com.Vikram.TranscationService.Service;

import com.Vikram.TranscationService.Client.BankClient;
import com.Vikram.TranscationService.DTO.BalanceUpdateRequest;
import com.Vikram.TranscationService.DTO.TransactionRequest;
import com.Vikram.TranscationService.Entity.TranscationRecord;
import com.Vikram.TranscationService.Repository.TranscationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TrascationService {

    private final TranscationRepo transcationRepo;
    private final BankClient bankClient;

    public TrascationService(TranscationRepo transcationRepo, BankClient bankClient) {
        this.transcationRepo = transcationRepo;
        this.bankClient = bankClient;
    }

    @Transactional
    public TranscationRecord deposit(String accountNumber,
                                     BigDecimal ammount) {
        validateAmmount(ammount);
        bankClient.creditAmount(accountNumber, new BalanceUpdateRequest(ammount)
        );
        TranscationRecord transcationRecord = new TranscationRecord();
        transcationRecord.setToAccountNumber(accountNumber);
        transcationRecord.setAmount(ammount);
        transcationRecord.setTranscationType("DEPOSIT");
        transcationRecord.setStatus("success");
        transcationRecord.setTrascationDate(LocalDateTime.now());
        return transcationRepo.save(transcationRecord);

    }

    @Transactional
    public TranscationRecord withdraw(
            String accountNumber, BigDecimal ammount
    ) {
        validateAmmount(ammount);
        bankClient.debitAmount(
                accountNumber,
                new BalanceUpdateRequest(ammount)
        );
        TranscationRecord transcationRecord = new TranscationRecord();
        transcationRecord.setFromAccountNumber(accountNumber);
        transcationRecord.setAmount(ammount);
        transcationRecord.setTranscationType("withdraw");
        transcationRecord.setStatus("success");
        transcationRecord.setTrascationDate(LocalDateTime.now());
        return transcationRepo.save(transcationRecord);
    }

    @Transactional
    public TranscationRecord transfer(TransactionRequest transactionRequest) {
        String from = transactionRequest.getFromAccountNumber();
        String to = transactionRequest.getToAccountNumber();
        BigDecimal ammount = transactionRequest.getAmount();
        validateAmmount(ammount);
        if (from == null || to == null
                || from.isBlank() || to.isBlank()) {
            throw new IllegalArgumentException("both account numbers are required");
        }
        if (from.equals(to)) {
            throw new IllegalArgumentException(
                    "Sender and receiver accounts cannot be the same"
            );
        }
        bankClient.debitAmount(
                from,
                new BalanceUpdateRequest(ammount)
        );
        try {
            bankClient.creditAmount(
                    to,
                    new BalanceUpdateRequest(ammount)
            );
            TranscationRecord transcationRecord = new TranscationRecord();

            transcationRecord.setFromAccountNumber(from);
            transcationRecord.setToAccountNumber(to);
            transcationRecord.setAmount(ammount);
            transcationRecord.setTranscationType("Transfer");
            transcationRecord.setStatus("success");
            transcationRecord.setTrascationDate(LocalDateTime.now());
            return transcationRepo.save(transcationRecord);
        } catch (RuntimeException exception) {
            try {
                bankClient.creditAmount(
                        from, new BalanceUpdateRequest()
                );

            } catch (RuntimeException refundException) {
                TranscationRecord failed = createTransferRecord(from, to,
                        ammount, "compensation failed");
                return transcationRepo.save(failed);
            }
            TranscationRecord failed = createTransferRecord(
                    from, to, ammount, "failed"
            );
            return transcationRepo.save(failed);

        }

    }

    private TranscationRecord createTransferRecord(
            String from, String to,
            BigDecimal amount, String status) {

        TranscationRecord transaction = new TranscationRecord();

        transaction.setFromAccountNumber(from);
        transaction.setToAccountNumber(to);
        transaction.setAmount(amount);
        transaction.setTranscationType("TRANSFER");
        transaction.setStatus(status);
        transaction.setTrascationDate(LocalDateTime.now());

        return transaction;
    }

    private void validateAmmount(BigDecimal ammount) {
        if (ammount == null || ammount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Ammount must be greater than zero"
            );
        }
    }

    public List<TranscationRecord> getAllTransactions() {
        return transcationRepo.findAll();
    }
}
