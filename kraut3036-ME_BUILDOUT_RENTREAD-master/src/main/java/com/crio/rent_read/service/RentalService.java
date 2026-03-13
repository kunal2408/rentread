package com.crio.rent_read.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.repository.RentalRepository;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final BookRepository bookRepository;

    public RentalService(RentalRepository rentalRepository,
                         BookRepository bookRepository) {
        this.rentalRepository = rentalRepository;
        this.bookRepository = bookRepository;
    }

    public Rental rentBook(User user, Long bookId) {

        // Use the new repository method
        List<Rental> active = rentalRepository.findAllByUserAndReturnedAtIsNull(user);

        if (active.size() >= 2) {
            throw new RuntimeException("Maximum 2 rentals allowed");
        }

        Book book = bookRepository.findById(bookId).orElseThrow();

        book.setAvailable(false);
        bookRepository.save(book); // Save book availability

        Rental rental = new Rental();
        rental.setUser(user);
        rental.setBook(book);
        rental.setRentedAt(java.time.LocalDateTime.now());

        return rentalRepository.save(rental);
    }
}