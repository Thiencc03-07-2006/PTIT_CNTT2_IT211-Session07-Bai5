package com.example.bai5.aspect;

import com.example.bai5.dto.TransactionRequest;
import com.example.bai5.exception.HighRiskException;
import com.example.bai5.exception.InvalidAddressException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class TransactionAspect {
    @Around("execution(* com.example.bai5.service.TransactionService.performTransaction(..))")
    public Object validateTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        TransactionRequest request = (TransactionRequest) joinPoint.getArgs()[0];
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Số tiền phải lớn hơn 0");
        }
        if (request.getReceiverWallet() == null || request.getReceiverWallet().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví không hợp lệ");
        }
        if (request.getAmount() > 10000) {
            throw new HighRiskException("Giao dịch vượt quá 10.000 USD, cần duyệt thủ công");
        }
        log.info("Transaction => wallet={}, amount={}", request.getReceiverWallet(), request.getAmount());
        return joinPoint.proceed();
    }
}