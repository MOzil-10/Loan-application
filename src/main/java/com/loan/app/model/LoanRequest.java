package com.loan.app.model;

import lombok.Data;

@Data
public class LoanRequest {
    private String customerName;
    private Double amount;
    private String email;
}