package ${package}.common;

/**
 * Excepción de dominio para recursos inexistentes. Se traduce a HTTP 404
 * en {@link GlobalExceptionHandler}.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
