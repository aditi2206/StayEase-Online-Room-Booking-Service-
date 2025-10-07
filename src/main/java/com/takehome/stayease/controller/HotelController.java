package com.takehome.stayease.controller;

import java.util.List;
import com.takehome.stayease.dto.UpdateHotelRequest;
import com.takehome.stayease.dto.UpdateHotelResponse;
import com.takehome.stayease.entity.Hotel;
import com.takehome.stayease.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    HotelService hotelService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        Hotel response = hotelService.createHotel(hotel);
        return ResponseEntity.ok(response);
        
    }

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels(){
        List<Hotel> hotels = hotelService.allHotels();
        return ResponseEntity.ok(hotels);
    }

    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<UpdateHotelResponse> updateHotel(@PathVariable Long id,
                                         @RequestBody UpdateHotelRequest request) {
        UpdateHotelResponse updatedHotel = hotelService.updateHotel(id, request);
        return ResponseEntity.ok(updatedHotel);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{hotel_id}")
    public ResponseEntity<?> deleteHotel(@PathVariable Long hotel_id){
        hotelService.deleteHotel(hotel_id);
        return ResponseEntity.noContent().build();
    }
    
}
