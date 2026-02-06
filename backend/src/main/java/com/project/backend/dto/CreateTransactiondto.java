package com.project.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CreateTransactiondto {
    private String transactionID;
    private String fromAccount;
    private String toAccount;
    private Double amount;
}
