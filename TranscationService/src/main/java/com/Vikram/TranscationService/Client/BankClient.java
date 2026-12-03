package com.Vikram.TranscationService.Client;

import com.Vikram.TranscationService.DTO.AccountResponse;
import com.Vikram.TranscationService.DTO.BalanceUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "BANKSERVER"
)
public interface BankClient {

    @GetMapping("/bank/number/{accountNumber}")
    public AccountResponse getAccountByNumber(@PathVariable("accountNumber")
                                              String accountNumber
    );

    @PutMapping("/bank/{accountNumber}/debit")
    AccountResponse debitAmount(
            @PathVariable("accountNumber") String accountNumber,
            @RequestBody BalanceUpdateRequest request
    );

    @PutMapping("/bank/{accountNumber}/credit")
    AccountResponse creditAmount(
            @PathVariable("accountNumber") String accountNumber,
            @RequestBody BalanceUpdateRequest request
    );


}
