package com.Vikram.BankServer.Controller;

import com.Vikram.BankServer.DTO.BalanceUpdateRequest;
import com.Vikram.BankServer.Entity.Account;
import com.Vikram.BankServer.Service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {
    @Autowired
    private BankService bankService;

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return bankService.createAccount(account);
    }

    @GetMapping("/getAllAccounts")
    public List<Account> getAllAccounts() {
        return bankService.getAllAccounts();
    }
    @GetMapping("/getAccountById/{Id}")
    public Account getAccountById(@PathVariable  Long Id) {
        return bankService.getAccountById(Id);
    }
    @GetMapping("/number/{accountNumber}")
    public Account getAccountByNumber(
            @PathVariable String accountNumber) {

        return bankService.getAccountByNumber(accountNumber);
    }
    @PutMapping("/{accountNumber}/debit")
    public Account debitAmount(
            @PathVariable String accountNumber,
            @RequestBody BalanceUpdateRequest request) {

        return bankService.debitAmmount(
                accountNumber, request.getAmount());
    }

    @PutMapping("/{accountNumber}/credit")
    public Account creditAmount(
            @PathVariable String accountNumber,
            @RequestBody BalanceUpdateRequest request) {

        return bankService.creditAmmount(
                accountNumber, request.getAmount());
    }
}
