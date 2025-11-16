package com.springReactApp2.exception;

// Importing HttpStatus codes for responses
import org.springframework.http.HttpStatus;
// Handles validation errors thrown when @Valid fails
import org.springframework.web.bind.MethodArgumentNotValidException;
// Used to specify which method handles which exception
import org.springframework.web.bind.annotation.ExceptionHandler;
// Used to set the HTTP status for the response
import org.springframework.web.bind.annotation.ResponseStatus;
// Marks this class as a global exception handler for all controllers
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

    // This class globally handles exceptions thrown from any controller
    @RestControllerAdvice
    public class CustomExceptionHandler {

        // Sets the response status to 400 BAD_REQUEST
        @ResponseStatus(HttpStatus.BAD_REQUEST)
        // This method handles any MethodArgumentNotValidException (thrown by @Valid)
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public Map<String, String> handleException(MethodArgumentNotValidException ex) {

            // Create a map to store error messages for each invalid field
            Map<String, String> errors = new HashMap<>();

            // Loop through all validation errors (field errors)
            ex.getBindingResult()
                    .getFieldErrors()
                    // For each field error, store: fieldName → errorMessage
                    .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

            // Return all validation errors as JSON
            return errors;
        }

        // Sets HTTP 404 status when this handler is triggered
        @ResponseStatus(HttpStatus.NOT_FOUND)
        // This handles StudentNotFoundException thrown anywhere in the app
        @ExceptionHandler(StudentNotFoundException.class)
        public Map<String, String> userNotFound(StudentNotFoundException ex) {

            // Create a JSON error response
            Map<String, String> error = new HashMap<>();
            // Put the exception message into the response body
            error.put("error", ex.getMessage());

            // Return the message as JSON
            return error;
        }

        // Sets HTTP 400 BAD_REQUEST for already-existing student case
        @ResponseStatus(HttpStatus.BAD_REQUEST)
        // Handles StudentAlreadyExistsException
        @ExceptionHandler(StudentAlreadyExistsException.class)
        public Map<String, String> userNotFound(StudentAlreadyExistsException ex) {

            // Create a JSON error
            Map<String, String> error = new HashMap<>();
            // Put the exception message as "error"
            error.put("error", ex.getMessage());

            // Return the message
            return error;
        }
    }
