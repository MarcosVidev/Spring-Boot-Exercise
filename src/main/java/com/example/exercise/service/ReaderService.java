package com.example.exercise.service;

import com.example.exercise.entities.Reader;
import com.example.exercise.repositories.ReaderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReaderService {
    private ReaderRepository readerRepository;
    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }
    public List<Reader> findAll() {
        return readerRepository.findAll();
    }
    public Reader findById(Long id) {
        Optional<Reader> reader =  readerRepository.findById(id);
        return reader.orElse(null);
    }
}
