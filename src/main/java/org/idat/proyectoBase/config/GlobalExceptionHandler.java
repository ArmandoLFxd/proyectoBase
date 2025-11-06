package org.idat.proyectoBase.config;
import org.idat.proyectoBase.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice // Clase maneja excepciones de todos los Controllers
public class GlobalExceptionHandler {

    // 1. Manejo de Errores de Validación (@Valid, @NotNull, @NotBlank, etc.)
    // Retorna HTTP 400 Bad Request
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        // Mapea todos los errores de campo en un JSON legible
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        // Retorna un objeto JSON con la lista de campos y sus mensajes de error
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    // 2. Manejo de Recurso No Encontrado (ej: GET /solicitudes/999)
    // Retorna HTTP 404 Not Found
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ex) {
        // Retorna el mensaje de la excepción (ej: "Solicitud no encontrada...")
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // 3. Fallback: Manejo de Errores Genéricos (500 Internal Server Error)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGlobalException(Exception ex) {
        // Captura cualquier error no manejado
        return new ResponseEntity<>("Ocurrió un error interno del servidor: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}