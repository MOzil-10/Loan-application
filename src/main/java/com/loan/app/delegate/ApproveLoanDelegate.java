package com.loan.app.delegate;

import com.loan.app.model.entity.LoanApplication;
import com.loan.app.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("approveLoanDelegate")
@RequiredArgsConstructor
public class ApproveLoanDelegate implements JavaDelegate {

    private final LoanRepository loanRepository;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Long loanId = (Long) execution.getVariable("loanId");

        LoanApplication loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus("APPROVED");
        loanRepository.save(loan);

        System.out.println("Loan ID " + loanId + " has been officially APPROVED in the DB.");
    }
}
