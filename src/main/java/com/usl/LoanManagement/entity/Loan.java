package com.usl.LoanManagement.entity;

import com.usl.LoanManagement.eenum.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private Double principalAmount;

    private Double interestRate;

    private Integer tenureMonths;

    private Status status;

    private LocalDate createdDate;

    private Double emiAmount;

    private Double remainingBalance;
}
