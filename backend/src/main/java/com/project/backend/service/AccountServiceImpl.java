package com.project.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.backend.dto.CreateAccountdto;
import com.project.backend.entity.Account;
import com.project.backend.entity.AccountStatus;
import com.project.backend.exception.AccountInactiveException;
import com.project.backend.exception.AccountNotFoundException;
import com.project.backend.repository.AccountRepository;

@Service
@Transactional(readOnly = true)
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository accountRepository;

    @Override
    @Transactional
    public Account createAccount(CreateAccountdto dto) {
        Account account = new Account();
        account.setAccountID(dto.getAccountID());
        account.setBalance(dto.getBalance());
        account.setStatus(AccountStatus.ACTIVE);
        return accountRepository.save(account);
    }

    @Override
    public Account findByAccountID(String accountID) {
        return accountRepository.findByAccountID(accountID)
                .orElseThrow(() -> new AccountNotFoundException(accountID));
    }

    @Override
    public Double getBalance(String accountID) {
        Account account = findByAccountID(accountID);
        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new AccountInactiveException(accountID);
        }
        return account.getBalance();
    }
}
