package com.scotiabank.consul.exception;
import com.scotiabank.consul.model.dto.EmptyDataResponse;
import com.scotiabank.consul.model.dto.Notification;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Maneja excepciones de validación
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<EmptyDataResponse> handleConstraintViolation(
            ConstraintViolationException ex, WebRequest request) {
        log.error("Validation error: {}", ex.getMessage());
        Notification notification = Notification.builder()
                .category("VALIDATION")
                .code("INVALID_PARAMETER")
                .message("Invalid request parameter")
                .description(ex.getMessage())
                .severity("ERROR")
                .uuid(UUID.randomUUID())
                .timestamp(LocalDateTime.now())
                .build();
        EmptyDataResponse response = EmptyDataResponse.builder()
                .data(null)
                .notifications(Collections.singletonList(notification))
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    /**
     * Maneja excepciones de recurso no encontrado
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<EmptyDataResponse> handleResourceNotFound(
            ResourceNotFoundException ex, WebRequest request) {
        log.error("Resource not found: {}", ex.getMessage());
        Notification notification = Notification.builder()
                .category("RESOURCE")
                .code("NOT_FOUND")
                .message("Resource not found")
                .description(ex.getMessage())
                .severity("ERROR")
                .uuid(UUID.randomUUID())
                .timestamp(LocalDateTime.now())
                .build();
        EmptyDataResponse response = EmptyDataResponse.builder()
                .data(null)
                .notifications(Collections.singletonList(notification))
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    /**
     * Maneja excepciones de autenticación
     */
    @ExceptionHandler(org.springframework.security.core.AuthenticationException.class)
    public ResponseEntity<EmptyDataResponse> handleAuthenticationException(
            Exception ex, WebRequest request) {
        log.error("Authentication error: {}", ex.getMessage());
        Notification notification = Notification.builder()
                .category("SECURITY")
                .code("UNAUTHORIZED")
                .message("Authentication required")
                .description("Valid authentication credentials are required")
                .severity("ERROR")
                .uuid(UUID.randomUUID())
                .timestamp(LocalDateTime.now())
                .build();
        EmptyDataResponse response = EmptyDataResponse.builder()
                .data(null)
                .notifications(Collections.singletonList(notification))
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
    /**
     * Maneja excepciones de autorización
     */
    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    public ResponseEntity<EmptyDataResponse> handleAccessDeniedException(
            Exception ex, WebRequest request) {
        log.error("Access denied: {}", ex.getMessage());
        Notification notification = Notification.builder()
                .category("SECURITY")
                .code("FORBIDDEN")
                .message("Access denied")
                .description("You don't have permission to access this resource")
                .severity("ERROR")
                .uuid(UUID.randomUUID())
                .timestamp(LocalDateTime.now())
                .build();
        EmptyDataResponse response = EmptyDataResponse.builder()
                .data(null)
                .notifications(Collections.singletonList(notification))
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
    /**
     * Maneja todas las demás excepciones
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<EmptyDataResponse> handleGlobalException(
            Exception ex, WebRequest request) {
        log.error("Internal server error: ", ex);
        Notification notification = Notification.builder()
                .category("SYSTEM")
                .code("INTERNAL_ERROR")
                .message("Internal server error")
                .description("An unexpected error occurred. Please try again later.")
                .severity("ERROR")
                .uuid(UUID.randomUUID())
                .timestamp(LocalDateTime.now())
                .build();
        EmptyDataResponse response = EmptyDataResponse.builder()
                .data(null)
                .notifications(Collections.singletonList(notification))
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}