package com.takehome.stayease.controller;

import com.takehome.stayease.dto.BookingRequest;
import com.takehome.stayease.dto.BookingResponse;
import com.takehome.stayease.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/{hotel_id}")
    public ResponseEntity<BookingResponse> createBooking(@PathVariable Long hotel_id, 
                @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(hotel_id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{booking_id}")
    public ResponseEntity<BookingResponse> getBookingById(@PathVariable Long booking_id){
        BookingResponse reponse = bookingService.getBookingById(booking_id);
        return ResponseEntity.ok(reponse);
    }

    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @DeleteMapping("/{booking_id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Long booking_id){
        bookingService.deletebooking(booking_id);
        return ResponseEntity.noContent().build();
    }
    
}
