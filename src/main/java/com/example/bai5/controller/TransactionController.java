package com.example.bai5.controller;

import com.example.bai5.dto.TransactionRequest;
import com.example.bai5.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public String createTransaction(@RequestBody TransactionRequest request) {
        return transactionService.performTransaction(request);
    }
}