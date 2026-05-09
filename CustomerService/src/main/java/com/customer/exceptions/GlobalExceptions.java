package com.customer.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

//import static jdk.nashorn.internal.runtime.Context.err;


@ControllerAdvice
public class GlobalExceptions {

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(ConflictException ex) {
       ErrorResponse response = new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT.value(), "Conflict");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
