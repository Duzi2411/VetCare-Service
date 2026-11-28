package bg.softuni.vetcareservice.config;

import bg.softuni.vetcareservice.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleResourceNotFoundShouldReturnNotFound() {
        ResourceNotFoundException exception =
                new ResourceNotFoundException("Услугата не е намерена.");

        ResponseEntity<Map<String, Object>> response =
                handler.handleResourceNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().get("status"));
        assertEquals("Not Found", response.getBody().get("error"));
        assertEquals(
                "Услугата не е намерена.",
                response.getBody().get("message")
        );
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void handleIllegalArgumentShouldReturnConflict() {
        IllegalArgumentException exception =
                new IllegalArgumentException("Вече съществува услуга с това име.");

        ResponseEntity<Map<String, Object>> response =
                handler.handleIllegalArgument(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().get("status"));
        assertEquals("Conflict", response.getBody().get("error"));
        assertEquals(
                "Вече съществува услуга с това име.",
                response.getBody().get("message")
        );
        assertNotNull(response.getBody().get("timestamp"));
    }

    @Test
    void handleGeneralExceptionShouldReturnInternalServerError() {
        Exception exception = new Exception("Unexpected error");

        ResponseEntity<Map<String, Object>> response =
                handler.handleGeneralException(exception);

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().get("status"));
        assertEquals(
                "Internal Server Error",
                response.getBody().get("error")
        );
        assertEquals(
                "Възникна неочаквана грешка.",
                response.getBody().get("message")
        );
        assertNotNull(response.getBody().get("timestamp"));
    }
}