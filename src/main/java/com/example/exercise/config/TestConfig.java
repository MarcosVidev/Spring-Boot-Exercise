package com.example.exercise.config;

import com.example.exercise.entities.Book;
import com.example.exercise.entities.Loan;
import com.example.exercise.entities.Reader;
import com.example.exercise.entities.enums.LoanStatus;
import com.example.exercise.repositories.BookRepository;
import com.example.exercise.repositories.LoanRepository;
import com.example.exercise.repositories.ReaderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Arrays;

@RestController
@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;
    private final ReaderRepository readerRepository;
    public TestConfig(BookRepository bookRepository,LoanRepository loanRepository,ReaderRepository readerRepository ) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
        this.readerRepository = readerRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        Book book = Book.builder()
                .id(null)
                .title("A estranha na Cama")
                .author("Raphael Montes")
                .build();
        Book book1 = Book.builder()
                .id(null)
                .title("Jantar Secreto")
                .author("Raphael Montes")
                .build();
        Book book2 = Book.builder()
                .id(null)
                .title("Dias Perfeitos")
                .author("Raphael Montes")
                .build();
        Reader reader = Reader.builder()
                .id(null)
                .name("Marcos Vinicius")
                .email("munizvinicius439@gmail.com")
                .phone("71988888888")
                .build();
        Reader reader1 = Reader.builder()
                .id(null)
                .name("Maria")
                .email("maria@gmail.com")
                .phone("719822222222")
                .build();
        Reader reader2 = Reader.builder()
                .id(null)
                .name("Alex")
                .email("alex@gmail.com")
                .phone("719666666666")
                .build();
        Loan loan = Loan.builder()
                .loanId(null)
                .loanDate(Instant.parse("2019-06-20T19:53:07Z"))
                .book(book)
                .reader(reader1)
                .loanStatus(LoanStatus.ACTIVE)
                .build();
        Loan loan1 = Loan.builder()
                .loanId(null)
                .loanDate(Instant.parse("2019-07-21T03:42:10Z"))
                .book(book1)
                .reader(reader)
                .loanStatus(LoanStatus.RETURNED)
                .build();
        Loan loan2 = Loan.builder()
                .loanId(null)
                .loanDate(Instant.parse("2019-07-22T15:21:22Z"))
                .book(book2)
                .reader(reader2)
                .loanStatus(LoanStatus.LATE)
                .build();
        bookRepository.saveAll(Arrays.asList(book, book1, book2));
        readerRepository.saveAll(Arrays.asList(reader, reader1, reader2));
        loanRepository.saveAll(Arrays.asList(loan, loan1, loan2));
    }
}
