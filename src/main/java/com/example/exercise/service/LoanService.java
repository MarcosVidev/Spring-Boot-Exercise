package com.example.exercise.service;

import com.example.exercise.entities.Loan;
import com.example.exercise.repositories.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class LoanService {
    private final LoanRepository loanRepository;
    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }
    public List<Loan> findAll() {
        return loanRepository.findAll();
    }
}
