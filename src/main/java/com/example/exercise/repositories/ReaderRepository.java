package com.example.exercise.repositories;

import com.example.exercise.entities.Book;
import com.example.exercise.entities.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {

}
