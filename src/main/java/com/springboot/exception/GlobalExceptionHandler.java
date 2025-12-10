package com.springboot.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.springboot.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ❌ Handle Duplicate partNumber
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ResponseStructure<Object>> handleDuplicate(DuplicateResourceException ex) {

        ResponseStructure<Object> response = new ResponseStructure<>(
                409,
                ex.getMessage(),
                null
        );

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }


    // ❌ Handle Bad Request (price negative, stock negative, etc.)
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ResponseStructure<Object>> handleBadRequest(BadRequestException ex) {

        ResponseStructure<Object> response = new ResponseStructure<>(
                400,
                ex.getMessage(),
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    // ❌ Handle validation errors (@Valid errors for DTO)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Object>> handleValidation(MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse("Invalid input");

        ResponseStructure<Object> response = new ResponseStructure<>(
                400,
                message,
                null
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    // ❌ Catch-all fallback for unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseStructure<Object>> handleGeneral(Exception ex) {

        ResponseStructure<Object> response = new ResponseStructure<>(
                500,
                "An unexpected error occurred: " + ex.getMessage(),
                null
        );

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}