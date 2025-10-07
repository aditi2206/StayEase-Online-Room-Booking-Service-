package com.takehome.stayease.exceptions;

public class NoRoomsAvailableException extends RuntimeException {
    public NoRoomsAvailableException(String message){
        super(message);
    }
    
}
