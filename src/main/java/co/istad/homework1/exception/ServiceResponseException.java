package co.istad.homework1.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ServiceResponseException {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException exception){
        Map<String, Object> err = new HashMap<>();
        err.put("status", exception.getStatusCode().value());
        err.put("message", exception.getReason());
        err.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(err, exception.getStatusCode());
    }
}
