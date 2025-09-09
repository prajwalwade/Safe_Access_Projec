package com.SafeAccess.exception;

public class UserExitsException extends RuntimeException{
    public UserExitsException(String message){
        super(message);
    }
}
