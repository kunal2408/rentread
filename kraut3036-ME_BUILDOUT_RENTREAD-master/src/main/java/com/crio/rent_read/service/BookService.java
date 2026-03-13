package com.crio.rent_read.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.crio.rent_read.entity.Book;
import com.crio.rent_read.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book save(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }
}