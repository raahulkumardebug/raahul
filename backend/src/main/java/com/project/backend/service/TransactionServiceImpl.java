package com.project.backend.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.backend.dto.CreateTransactiondto;
import com.project.backend.entity.Account;
import com.project.backend.entity.AccountStatus;
import com.project.backend.entity.Transaction;
import com.project.backend.entity.TransactionStatus;
import com.project.backend.exception.AccountInactiveException;
import com.project.backend.exception.AccountNotFoundException;
import com.project.backend.exception.InsufficientBalanceException;
import com.project.backend.repository.TransactionLogRepository;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {
    @Autowired
    private AccountService accountService;
    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Override
    public Transaction createTransaction(CreateTransactiondto dto) {
        try {
            Account from = accountService.findByAccountID(dto.getFromAccount());
            Account to = accountService.findByAccountID(dto.getToAccount());

            if (from.getStatus() != AccountStatus.ACTIVE || to.getStatus() != AccountStatus.ACTIVE) {
                throw new AccountInactiveException(dto.getFromAccount() + " or " + dto.getToAccount());
            }

            Double fromBalance = accountService.getBalance(dto.getFromAccount());
            if (fromBalance < dto.getAmount()) {
                throw new InsufficientBalanceException("Insufficient balance in " + dto.getFromAccount());
            }

            // Perform transfer
            from.setBalance(fromBalance - dto.getAmount());
            to.setBalance(to.getBalance() + dto.getAmount());
            // Note: Save accounts via AccountService if needed; here direct for atomicity

            Transaction tx = new Transaction();
            tx.setTransactionID(dto.getTransactionID());
            tx.setFromAccount(dto.getFromAccount());
            tx.setToAccount(dto.getToAccount());
            tx.setAmount(dto.getAmount());
            tx.setTimestamp(LocalDateTime.now());
            tx.setStatus(TransactionStatus.SUCCESS);
            return transactionLogRepository.save(tx);

        } catch (AccountNotFoundException | AccountInactiveException | InsufficientBalanceException e) {
            // Log failed tx
            Transaction failedTx = new Transaction();
            failedTx.setTransactionID(dto.getTransactionID());
            failedTx.setFromAccount(dto.getFromAccount());
            failedTx.setToAccount(dto.getToAccount());
            failedTx.setAmount(dto.getAmount());
            failedTx.setTimestamp(LocalDateTime.now());
            failedTx.setStatus(TransactionStatus.FAILED);
            transactionLogRepository.save(failedTx);
            throw e;  
        }
    }
}
