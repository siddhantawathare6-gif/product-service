package com.commerce.product.exception.global;

import com.commerce.product.exception.InsufficientStockException;
import com.commerce.product.exception.ProductNotFoundException;
import com.commerce.product.util.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ProductGlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ProductNotFoundException exception, HttpServletRequest request){
        return buildResponse(exception,request,HttpStatus.BAD_REQUEST,"PRODUCT_NOT_FOUND");
    }


    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(InsufficientStockException exception, HttpServletRequest request){
        return buildResponse(exception,request,HttpStatus.BAD_REQUEST,"INSUFFICIENT_STOCK");
    }


    private ResponseEntity<ErrorResponse> buildResponse(Exception ex, HttpServletRequest request,
                                                        HttpStatus httpStatus,String error){
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(httpStatus.value())
                .error(error)
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(errorResponse, httpStatus);
    }
}
