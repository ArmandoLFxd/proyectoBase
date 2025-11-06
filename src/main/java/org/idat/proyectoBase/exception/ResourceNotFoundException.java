package org.idat.proyectoBase.exception;

/**
 * Excepción personalizada para manejar casos donde un recurso no es encontrado.
 * Extiende RuntimeException (unchecked) para asegurar que Spring no la envuelva,
 * permitiendo que el GlobalExceptionHandler la intercepte correctamente y devuelva 404.
 */
public class ResourceNotFoundException extends RuntimeException {
    /**
     * Constructor que acepta el mensaje de error.
     * @param message El mensaje que describe el recurso no encontrado (ej: "Solicitud con ID X no encontrada").
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
