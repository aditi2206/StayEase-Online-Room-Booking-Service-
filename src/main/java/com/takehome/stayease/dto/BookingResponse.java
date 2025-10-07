package com.takehome.stayease.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    
    private Long bookingId;
    private Long hotelId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

}
