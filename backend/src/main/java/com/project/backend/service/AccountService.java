package com.project.backend.service;

import com.project.backend.dto.CreateAccountdto;
import com.project.backend.entity.Account;

public interface AccountService {
    Account createAccount(CreateAccountdto dto);
    Account findByAccountID(String accountID);
    Double getBalance(String accountID);
}
