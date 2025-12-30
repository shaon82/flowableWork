package com.leads.workflow_demo.service;


import com.leads.workflow_demo.model.LoanRequest;
import com.leads.workflow_demo.repository.LoanRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    private final LoanRequestRepository repository;

    public LoanService(LoanRequestRepository repository) {
        this.repository = repository;
    }


    public List<LoanRequest> getAllLoans() {
        return repository.findAll();
    }

    public Optional<LoanRequest> getLoan(Long id) {
        return repository.findById(id);
    }

    public LoanRequest updateLoan(LoanRequest loanRequest) {
        return repository.save(loanRequest);
    }

    public LoanRequest createLoan(LoanRequest loanRequest) {
        return repository.save(loanRequest);
    }
}
