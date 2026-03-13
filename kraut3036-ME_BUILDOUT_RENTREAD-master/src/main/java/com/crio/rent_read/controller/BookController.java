package com.crio.rent_read.controller;

import com.crio.rent_read.entity.Book;
import com.crio.rent_read.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        book.setAvailable(true);
        return bookRepository.save(book);
    }
}