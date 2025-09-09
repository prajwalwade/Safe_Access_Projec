package com.SafeAccess.exception;

import com.SafeAccess.payload.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class ExceptionHandling {
    @ExceptionHandler(UserExitsException.class)
    public ResponseEntity<ErrorDto>handleUserExitsException(UserExitsException exception, WebRequest request){
        ErrorDto errorDto = new ErrorDto();
        errorDto.setDate(new Date());
        errorDto.setMessage(exception.getMessage());
        errorDto.setRequest(request.getDescription(false));
        return new ResponseEntity<>(errorDto, HttpStatus.CONFLICT);
    }
}
