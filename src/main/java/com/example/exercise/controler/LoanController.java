package com.example.exercise.controler;

import com.example.exercise.entities.Loan;
import com.example.exercise.repositories.LoanRepository;
import com.example.exercise.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("v1/loan")
public class LoanController {
    private final LoanService loanService;
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
    @GetMapping
    public ResponseEntity<List<Loan>> findAll()  {
        List<Loan> loans = loanService.findAll();
        return ResponseEntity.ok().body(loans);
    }
}
