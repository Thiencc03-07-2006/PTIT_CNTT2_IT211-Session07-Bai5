package com.example.bai5.service;

import com.example.bai5.dto.TransactionRequest;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(TransactionRequest request) {
        return "Giao dịch đã được ghi nhận";
    }
}