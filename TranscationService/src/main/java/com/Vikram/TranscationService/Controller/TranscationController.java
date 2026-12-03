package com.Vikram.TranscationService.Controller;

import com.Vikram.TranscationService.DTO.TransactionRequest;
import com.Vikram.TranscationService.Entity.TranscationRecord;
import com.Vikram.TranscationService.Service.TrascationService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/transcations")
public class TranscationController {
    private final TrascationService trascationService;

    public TranscationController(TrascationService trascationService) {
        this.trascationService = trascationService;
    }
    @PostMapping("/deposit/{accountNumber}")
    public TranscationRecord deposit(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal ammount
            ){
        return trascationService.deposit(accountNumber,ammount);
    }
    @PostMapping("/withdraw/{accountNumber}")
    public TranscationRecord withdraw(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal ammount
    ){
        return trascationService.withdraw(accountNumber,ammount);
    }
    @PostMapping("/transfer")
    public TranscationRecord transfer(
            @RequestBody TransactionRequest request
    ){
        return trascationService.transfer(request);
    }
    @GetMapping
    public List<TranscationRecord> getAllTranscations(){
        return trascationService.getAllTransactions();
    }
}
