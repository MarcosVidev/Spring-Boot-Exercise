package com.example.exercise.entities;

import com.example.exercise.entities.enums.LoanStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "tb_loans")
public class Loan implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;
    private Instant loanDate;
    private Integer loanStatus;
    @ManyToOne
    @JoinColumn(name = "book")
    private Book book;
    @ManyToOne
    @JoinColumn(name = "reader")
    private Reader reader;
    @Builder
    public Loan(Long loanId, Instant loanDate, Book book, Reader reader, LoanStatus loanStatus) {
        this.loanId = loanId;
        this.loanDate = loanDate;
        this.book = book;
        this.reader = reader;
        setLoanStatus(loanStatus);
    }
    public LoanStatus getLoanStatus() {
        return LoanStatus.valueOf(loanStatus);
    }
    public void setLoanStatus(LoanStatus loanStatus) {
        this.loanStatus = loanStatus.getCode();
    }
    public void BorrowBook(Book book) {
        this.book = book;
    }
}
