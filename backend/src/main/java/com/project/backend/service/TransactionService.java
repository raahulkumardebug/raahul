package com.project.backend.service;

import com.project.backend.dto.CreateTransactiondto;
import com.project.backend.entity.Transaction;

public interface TransactionService {
    Transaction createTransaction(CreateTransactiondto dto);
}
