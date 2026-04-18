package com.loan.app.delegate;

import com.loan.app.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("rejectLoanDelegate")
@RequiredArgsConstructor
public class RejectLoanDelegate implements JavaDelegate {

    private final LoanRepository loanRepository;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        // Get the ID we stored in the process variables
        Long loanId = (Long) execution.getVariable("loanId");

        // Update the record in our database
        loanRepository.findById(loanId).ifPresent(loan -> {
            loan.setStatus("REJECTED");
            loanRepository.save(loan);
        });

        System.out.println("Loan ID " + loanId + " has been REJECTED due to low credit score.");
    }
}
