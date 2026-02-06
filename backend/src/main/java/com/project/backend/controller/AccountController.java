package com.project.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.backend.dto.CreateAccountdto;
import com.project.backend.entity.Account;
import com.project.backend.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;  // Interface injected

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountdto dto) {
        Account account = accountService.createAccount(dto);
        return ResponseEntity.ok(account);
    }
}
