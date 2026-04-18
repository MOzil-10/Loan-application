package com.loan.app.delegate;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("creditCheckDelegate")
@RequiredArgsConstructor
public class CreditCheckDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        // Retrieve the amount passed from the Service to make a "smarter" decision
        Double amount = (Double) execution.getVariable("amount");

        // Simulating a credit check logic
        int score = (int) (Math.random() * 800);

        System.out.println("Checking credit for Loan ID: " + execution.getProcessBusinessKey());
        System.out.println("Requested Amount: " + amount + " | Generated Score: " + score);

        // This variable 'Score' is what your BPMN Gateway uses to decide the path
        execution.setVariable("score", score);
    }
}