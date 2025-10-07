package com.takehome.stayease.service;

import java.util.List;
import com.takehome.stayease.dto.UpdateHotelRequest;
import com.takehome.stayease.dto.UpdateHotelResponse;
import com.takehome.stayease.entity.Hotel;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.repo.HotelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HotelService {

    @Autowired
    HotelRepo hotelRepo;


    public Hotel createHotel(Hotel req){
        Hotel newHotel = new Hotel();
        newHotel.setName(req.getName());
        newHotel.setLocation(req.getLocation());
        newHotel.setDescription(req.getDescription());
        newHotel.setTotalRooms(req.getTotalRooms());
        newHotel.setAvailableRooms(req.getAvailableRooms());
        newHotel.setManager(null);

        return hotelRepo.save(newHotel);
        

    }

    public List<Hotel> allHotels(){
        return hotelRepo.findAll();
    }

    public UpdateHotelResponse updateHotel(Long id, UpdateHotelRequest req){
        Hotel hotel = hotelRepo.findById(id)
                      .orElseThrow(() -> new ResourceNotFoundException("Hotel does not exist"));
        
        if(req.getName() != null){
            hotel.setName(req.getName());
        }

        if(req.getAvailableRooms() != null){
            hotel.setAvailableRooms(req.getAvailableRooms());
        }

        hotelRepo.save(hotel);
        return new UpdateHotelResponse(hotel.getId(), hotel.getName(), hotel.getAvailableRooms());
        

    }

    public void deleteHotel(Long id){
        Hotel hotel = hotelRepo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Hotel does not exist"));
        hotelRepo.delete(hotel);
    }
    
}
