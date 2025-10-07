package com.takehome.stayease.service;

import java.time.LocalDate;
import com.takehome.stayease.dto.BookingRequest;
import com.takehome.stayease.dto.BookingResponse;
import com.takehome.stayease.entity.Booking;
import com.takehome.stayease.entity.Hotel;
import com.takehome.stayease.exceptions.InvalidBookingDateException;
import com.takehome.stayease.exceptions.NoRoomsAvailableException;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.repo.BookingRepo;
import com.takehome.stayease.repo.HotelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    HotelRepo hotelrepo;

    public BookingResponse createBooking(Long hotel_id, BookingRequest req){
        Hotel hotel = hotelrepo.findById(hotel_id)
                    .orElseThrow(() -> new ResourceNotFoundException("Hotel not exists"));

        if(hotel.getAvailableRooms() <= 0){
            throw new NoRoomsAvailableException("No rooms available");
        }
        if (req.getCheckInDate().isBefore(LocalDate.now())) {
            throw new InvalidBookingDateException("Check-in date must be in future");
        }
    
        if (!req.getCheckOutDate().isAfter(req.getCheckInDate())) {
            throw new InvalidBookingDateException("Check-out must be after check-in");
        }

        Booking booking = new Booking();
        booking.setHotel(hotel);
        booking.setCheckInDate(req.getCheckInDate());
        booking.setCheckOutDate(req.getCheckOutDate());

        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);

        bookingRepo.save(booking);
        hotelrepo.save(hotel);

        return new BookingResponse(booking.getBookingId(), hotel.getId(), 
                                booking.getCheckInDate(), booking.getCheckOutDate());

    }

    public BookingResponse getBookingById(Long id){
        Booking booking =  bookingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking does not exist!"));
        return new BookingResponse(booking.getBookingId(), booking.getHotel().getId(), booking.getCheckInDate(),
                                    booking.getCheckOutDate());
    }

    public void deletebooking(Long id){
        Booking booking = bookingRepo.findById(id).orElseThrow(() -> new 
                            ResourceNotFoundException("Booking not found!"));

        bookingRepo.delete(booking);
    }
    
}
