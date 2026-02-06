package com.project.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.project.backend.entity.Account;

@Component
public interface AccountRepository extends JpaRepository<Account, String>{
    Optional<Account> findByAccountID(String accountID);
}
// Add to existing interface



