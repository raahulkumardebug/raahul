package com.project.backend.exception;

public class AccountInactiveException extends RuntimeException {
    public AccountInactiveException(String accountId) {
        super("Account inactive: " + accountId);
    }
}
