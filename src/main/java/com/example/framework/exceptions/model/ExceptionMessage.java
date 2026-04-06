package com.example.framework.exceptions.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import java.util.HashMap;

@Data
public class ExceptionMessage {
    private String message;
    private Integer statusCode;
    private String method;
    private String statusText;
    private String path;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private HashMap<String, String> validationErrors;

    public ExceptionMessage(HttpServletRequest request, HttpStatus status, String message) {
        this.path = request.getRequestURI();
        this.method = request.getMethod();
        this.statusCode = status.value();
        this.message = message;
        this.statusText = status.getReasonPhrase();
    }

    public ExceptionMessage(HttpServletRequest request, HttpStatus status, String messsage, BindingResult result) {
        this.path = request.getRequestURI();
        this.message = messsage;
        this.method = request.getMethod();
        this.statusCode = status.value();
        addErrors(result);
    }

    private void addErrors(BindingResult result) {
        this.validationErrors = new HashMap<>();
        for(FieldError fieldError: result.getFieldErrors()) {
            this.validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
    }
}
