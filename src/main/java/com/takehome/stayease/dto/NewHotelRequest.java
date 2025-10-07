package com.takehome.stayease.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
public class NewHotelRequest {

    private String name;
    private String location;
    private String description;
    private int totalRooms;
    private int availableRooms;

    
}
