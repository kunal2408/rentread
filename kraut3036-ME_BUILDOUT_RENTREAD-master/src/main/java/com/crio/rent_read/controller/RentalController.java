package com.crio.rent_read.controller;

import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.repository.RentalRepository;
import com.crio.rent_read.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalRepository rentalRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public RentalController(RentalRepository rentalRepository, BookRepository bookRepository, UserRepository userRepository) {
        this.rentalRepository = rentalRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/rent")
    public Rental rentBook(@RequestParam Long userId, @RequestParam Long bookId) {
        User user = userRepository.findById(userId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        List<Rental> activeRentals = rentalRepository.findAllByUserAndReturnedAtIsNull(user);
        if (activeRentals.size() >= 2) {
            throw new RuntimeException("Maximum 2 active rentals allowed");
        }

        book.setAvailable(false);
        bookRepository.save(book);

        Rental rental = Rental.builder()
                .user(user)
                .book(book)
                .rentedAt(LocalDateTime.now())
                .build();

        return rentalRepository.save(rental);
    }

    @PostMapping("/return")
    public Rental returnBook(@RequestParam Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId).orElseThrow();
        rental.setReturnedAt(LocalDateTime.now());

        Book book = rental.getBook();
        book.setAvailable(true);
        bookRepository.save(book);

        return rentalRepository.save(rental);
    }
}