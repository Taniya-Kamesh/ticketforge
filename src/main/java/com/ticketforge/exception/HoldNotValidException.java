package com.ticketforge.exception;

public class HoldNotValidException extends  IllegalStateException  {
    public HoldNotValidException(String message) {
        super(message);
    }
}
