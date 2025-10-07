package com.takehome.stayease.exceptions;

public class InvalidBookingDateException extends RuntimeException {
    public InvalidBookingDateException(String message){
        super(message);
    }
    
}
