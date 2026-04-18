package com.loan.app.controller;

import com.loan.app.model.LoanRequest;
import com.loan.app.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/apply")
    public String applyLoan(@RequestBody LoanRequest request) {
        loanService.startLoanProcess(request);
        return "Loan process Strated";
    }
}
