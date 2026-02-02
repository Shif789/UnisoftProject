package com.usl.LoanManagement.repositories;

import com.usl.LoanManagement.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan,Long> {
}
