package com.Vikram.BankServer.Service;

import com.Vikram.BankServer.Entity.Account;
import com.Vikram.BankServer.Repository.BankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankService {

    @Autowired
    private BankRepository bankRepository;

    public Account createAccount(Account account) {
        if (account.getBalance() == null ||
                account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid opening balance");
        }
        return bankRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return bankRepository.findAll();
    }

    public Account getAccountById(Long Id) {
        return bankRepository.findById(Id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public Account getAccountByNumber(String accountNumber) {

        return bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }

    public Account debitAmmount(String accountNumber,BigDecimal ammount){
        Account account = getAccountByNumber(accountNumber);
        if(ammount ==null || ammount.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Amount Must be Greater Than Zero");
        }
        if(account.getBalance().compareTo(ammount)<0){
            throw new RuntimeException("Insufficient Balance");
        }
        account.setBalance(account.getBalance().subtract(ammount));
        return bankRepository.save(account);
    }
    public Account creditAmmount(String accountNumber ,BigDecimal ammount){
        Account account = getAccountByNumber(accountNumber);
        if(ammount == null || ammount.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        account.setBalance(account.getBalance().add(ammount));
        return bankRepository.save(account);
    }
}
