package com.usl.LoanManagement.model;

import com.usl.LoanManagement.eenum.Status;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SummaryResponse {
    private Long loandId;
    private String CustomerName;
    private Double principalAmount;

    private Double interestRate;

    private Integer tenureMonths;

    private Status status;

    private LocalDate createdDate;

    private Double emiAmount;

    private Double remainingBalance;

    private Double totalPaid;
}
