package com.naturedrive.controller;

import com.naturedrive.model.Booking;
import com.naturedrive.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    private final BookingRepository bookingRepository;

    @Autowired
    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // GET /api/bookings -> "Manage Trips" screen uses this
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // POST /api/bookings -> "Book Tour" step in your diagram
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }

    // PUT /api/bookings/1/pay -> "make payment & confirm booking" step in your diagram
    @PutMapping("/{id}/pay")
    public Booking payForBooking(@PathVariable Long id) {
        return bookingRepository.findById(id).map(booking -> {
            booking.setStatus("CONFIRMED");
            return bookingRepository.save(booking);
        }).orElse(null);
    }
}
