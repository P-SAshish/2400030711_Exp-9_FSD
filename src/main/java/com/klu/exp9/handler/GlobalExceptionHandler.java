package com.klu.exp9.handler;

import com.klu.exp9.exception.InvalidInputException;
import com.klu.exp9.exception.StudentNotFoundException;
import com.klu.exp9.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now().toString(),
            ex.getMessage(),
            404
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now().toString(),
            ex.getMessage(),
            400
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}