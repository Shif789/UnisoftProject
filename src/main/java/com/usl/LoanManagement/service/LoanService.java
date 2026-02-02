package com.usl.LoanManagement.service;

import com.usl.LoanManagement.eenum.Status;
import com.usl.LoanManagement.entity.Loan;
import com.usl.LoanManagement.entity.Payment;
import com.usl.LoanManagement.model.LoanModel;
import com.usl.LoanManagement.model.PaymentModel;
import com.usl.LoanManagement.model.SummaryResponse;
import com.usl.LoanManagement.repositories.LoanRepository;
import com.usl.LoanManagement.repositories.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final PaymentRepository paymentRepository;

    @Transactional(rollbackFor = Exception.class)
    public Boolean loanCreation(LoanModel loanModel){
        Loan loan = new Loan();
        loan.setCustomerName(loanModel.getCustomerName());
        loan.setInterestRate(loanModel.getInterestRate());
        loan.setPrincipalAmount(loanModel.getPrincipalAmount());
        loan.setTenureMonths(loanModel.getTenureMonths());

        Double totalExpectedToPay = loanModel.getPrincipalAmount()+ (loanModel.getPrincipalAmount() * (loanModel.getInterestRate() /100.00));

        Double totalEmi = totalExpectedToPay/ loanModel.getTenureMonths();

        loan.setEmiAmount(totalEmi);
        loan.setRemainingBalance(totalExpectedToPay);
        loan.setStatus(Status.ACTIVE);
        loan.setCreatedDate(LocalDate.now());

        loanRepository.save(loan);
        return true;
    }


    public Page<Loan> fetchAllLoans(Pageable pageable){
        return loanRepository.findAll(pageable);
    }

    public Boolean addPayment(PaymentModel paymentModel){
        Loan loan = loanRepository.findById(paymentModel.getLoandId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan not found with id: " + paymentModel.getLoandId()));

        Payment payment = new Payment();

        payment.setAmountPaid(paymentModel.getAmountPaid());
        payment.setPaymentDate(LocalDate.now());
        payment.setLoan(loan);

        Double prevRemainingBalance = loan.getRemainingBalance();
        if(prevRemainingBalance <= 0.00){
            loan.setStatus(Status.CLOSED);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan status is closed already!");
        }

        Double newRemainingBalance = prevRemainingBalance - paymentModel.getAmountPaid();
        loan.setRemainingBalance(newRemainingBalance);

        paymentRepository.save(payment);
        return true;
    }


    public SummaryResponse getLoanSummary(Long loanId){
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan not found with id: " + loanId));
        return null;
    }


}
