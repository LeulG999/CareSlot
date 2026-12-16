package com.leul.careslot.exception;

import com.leul.careslot.dto.ErrorResponse;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler{

   @ExceptionHandler(NotFoundException.class)
   public ResponseEntity<ErrorResponse> handleNotFound(Exception obj){
       ErrorResponse er= new ErrorResponse(
               HttpStatus.NOT_FOUND.value(),
               obj.getMessage(),
               LocalDateTime.now());
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
   }

   @ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(Exception obj){
       ErrorResponse er=new ErrorResponse(
               HttpStatus.CONFLICT.value(),
               obj.getMessage(),
               LocalDateTime.now());
       return ResponseEntity.status(HttpStatus.CONFLICT).body(er);
   }

   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException obj){
       String message=obj.getBindingResult().getFieldErrors()
               .stream()
               .map(error->error.getDefaultMessage())
               .collect(Collectors.joining(", "));
       ErrorResponse er=new ErrorResponse(
               HttpStatus.BAD_REQUEST.value(),
               message,
               LocalDateTime.now());
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(er);
   }
}
