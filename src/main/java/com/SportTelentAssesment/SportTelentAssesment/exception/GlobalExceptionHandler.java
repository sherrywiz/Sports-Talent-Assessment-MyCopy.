package com.SportTelentAssesment.SportTelentAssesment.exception;



import com.SportTelentAssesment.SportTelentAssesment.constants.ErrorMessage;
import com.SportTelentAssesment.SportTelentAssesment.dto.ResponseModel;
import com.SportTelentAssesment.SportTelentAssesment.utill.CommonResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseModel> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        log.error("Validation error: {}", ex.getMessage());

        Map<String, String> validationErrors = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                ErrorMessage.VALIDATION_ERROR,
                null,
                validationErrors
        );
        return ResponseEntity.badRequest().body(response);
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseModel> handleConstraintViolation(
            ConstraintViolationException ex) {

        log.error("Constraint violation: {}", ex.getMessage());

        Map<String, String> validationErrors = new HashMap<>();
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();
        for (ConstraintViolation<?> violation : violations) {
            validationErrors.put(violation.getPropertyPath().toString(), violation.getMessage());
        }

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                ErrorMessage.VALIDATION_ERROR,
                null,
                validationErrors
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseModel> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex) {

        log.error("HTTP message not readable: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                ErrorMessage.INVALID_REQUEST_BODY,
                null,
                null
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ResponseModel> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex) {

        log.error("Method not allowed: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.METHOD_NOT_ALLOWED,
                ErrorMessage.METHOD_NOT_ALLOWED,
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(response);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ResponseModel> handleMissingParameter(
            MissingServletRequestParameterException ex) {

        log.error("Missing parameter: {}", ex.getMessage());

        String message = String.format(ErrorMessage.MISSING_REQUEST_PARAMETER, ex.getParameterName());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                message,
                null,
                null
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseModel> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        log.error("Type mismatch: {}", ex.getMessage());

        String message = String.format(ErrorMessage.INVALID_REQUEST_PARAMETER, ex.getName());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                message,
                null,
                null
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ResponseModel> handleNoHandlerFound(
            NoHandlerFoundException ex) {

        log.error("No handler found: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.NOT_FOUND,
                ErrorMessage.NOT_FOUND,
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ResponseModel> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        log.error("Data integrity violation: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.CONFLICT,
                ErrorMessage.DATABASE_CONSTRAINT_VIOLATION,
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<ResponseModel> handleMissingServletRequestPartException(
            MissingServletRequestPartException ex) {

        log.error("Missing request part: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                ErrorMessage.MISSING_REQUEST,
                null,
                null
        );

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ResponseModel> handleHttpMediaTypeNotSupportedException(
            HttpMediaTypeNotSupportedException ex) {

        log.error("Media type not supported: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                ErrorMessage.INVALID_MEDIA_TYPE,
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(response);
    }

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ResponseModel> handelCustomException(CustomException e) {
        log.error("Custom exception: {}", e.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                e.getStatus(),
                e.getMessage(),
                null,
                null);
        return ResponseEntity.status(e.getStatus()).body(response);
    }

    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<ResponseModel> handleFileNotFoundException(
            FileNotFoundException ex) {

        log.error("File not found: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                null,
                null
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

   /* @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ResponseModel> handleBadCredentialsException(
            BadCredentialsException ex) {

        log.error("Bad credentials: {}", ex.getMessage());
        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.UNAUTHORIZED,
                ErrorMessage.INVALID_CREDENTIALS
                , null, null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(InternalAuthenticationServiceException.class)
    public ResponseEntity<ResponseModel> handleInternalAuthenticationServiceException(
            InternalAuthenticationServiceException ex) {

        log.error("Internal authentication service exception: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.UNAUTHORIZED,
                ErrorMessage.INVALID_CREDENTIALS
                , null, null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }*/


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseModel> handleRuntimeException(
            RuntimeException ex) {

        log.error("Runtime error: {}", ex.getMessage());

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorMessage.INTERNAL_SERVER_ERROR,
                null,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseModel> handleGenericException(
            Exception ex) {

        log.error("Unexpected error: {}", ex.getMessage(), ex);

        ResponseModel response = CommonResponse.createResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorMessage.INTERNAL_SERVER_ERROR,
                null,
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

}

