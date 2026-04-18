package com.loan.app.service;

import com.loan.app.model.LoanRequest;
import com.loan.app.model.entity.LoanApplication;
import com.loan.app.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanService {

    private final RuntimeService runtimeService;
    private final LoanRepository loanRepository;

    public void startLoanProcess(LoanRequest request) {
        try {
            log.info("Starting process for customer: {}", request.getCustomerName());

            LoanApplication loan = new LoanApplication();
            loan.setCustomerName(request.getCustomerName());
            loan.setAmount(request.getAmount());
            loan.setStatus("PENDING");
            loan = loanRepository.save(loan);

            log.info("Saved loan to DB with ID: {}", loan.getId());

            Map<String, Object> variables = new HashMap<>();
            variables.put("loanId", loan.getId());
            variables.put("amount", loan.getAmount());

            runtimeService.startProcessInstanceByKey("loan-process", String.valueOf(loan.getId()), variables);
            log.info("Camunda process started successfully for BusinessKey: {}", loan.getId());

        } catch (Exception e) {
            log.error("FAILED to start loan process: {}", e.getMessage(), e);
            throw e;
        }
    }
}