package com.jalana.coding_skills.exception;

import com.jalana.coding_skills.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.InvalidObjectException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidObjectException.class )
    public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidObjectException exception){
        ErrorResponse response= ErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .error("BAD_REQUEST")
                .message(exception.getMessage())
                .build();
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception e){
        ErrorResponse errorResponse =ErrorResponse.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("INTERNAL_SERVER_ERROR")
                .message(e.getMessage())
                .build();
        return ResponseEntity.internalServerError().body(errorResponse);
    }

}
