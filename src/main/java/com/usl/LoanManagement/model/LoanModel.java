package com.usl.LoanManagement.model;

import lombok.Data;

@Data
public class LoanModel {
    private String customerName;
    private Double principalAmount;
    private Double interestRate;
    private Integer tenureMonths;
}
