package com.example.exercise.repositories;

import com.example.exercise.entities.Book;
import com.example.exercise.entities.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

}
