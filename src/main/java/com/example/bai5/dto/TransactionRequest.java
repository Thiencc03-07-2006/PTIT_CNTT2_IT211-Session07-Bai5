package com.example.bai5.dto;

import lombok.Data;

@Data
public class TransactionRequest {

    private String receiverWallet;
    private double amount;
}