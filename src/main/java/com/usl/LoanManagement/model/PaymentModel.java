package com.usl.LoanManagement.model;

import lombok.Data;

@Data
public class PaymentModel {
    private Long loandId;
    private Double amountPaid;
}
