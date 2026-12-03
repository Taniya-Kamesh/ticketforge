package com.ticketforge.exception;

public class NotLoggedInException extends  Exception{
    public NotLoggedInException() {
        super("You must be logged in");
    }
}
