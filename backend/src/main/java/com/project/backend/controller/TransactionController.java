package com.project.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.backend.dto.CreateTransactiondto;
import com.project.backend.entity.Transaction;
import com.project.backend.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;  // Interface injected

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody CreateTransactiondto dto) {
        Transaction transaction = transactionService.createTransaction(dto);
        return ResponseEntity.ok(transaction);
    }
}
