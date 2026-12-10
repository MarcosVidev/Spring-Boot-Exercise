package com.example.exercise.controler;

import com.example.exercise.entities.Reader;
import com.example.exercise.service.ReaderService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("v1/reader")
public class ReaderController {
    private final ReaderService readerService;
    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }
    @GetMapping
    public ResponseEntity<List<Reader>> findAll() {
        List<Reader> readers = readerService.findAll();
        return ResponseEntity.ok().body(readers);
    }
    @GetMapping(value = "/{id}")
    public ResponseEntity<Reader> findById(@PathVariable Long id) {
        Reader reader = readerService.findById(id);
        return ResponseEntity.ok().body(reader);
    }
}
