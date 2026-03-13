package com.crio.rent_read.repository;

import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    // Find active rentals (returnedAt is null) for a user
    List<Rental> findAllByUserAndReturnedAtIsNull(User user);
}