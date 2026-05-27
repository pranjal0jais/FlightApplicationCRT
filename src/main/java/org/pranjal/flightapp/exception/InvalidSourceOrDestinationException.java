package org.pranjal.flightapp.exception;

public class InvalidSourceOrDestinationException extends RuntimeException {
    public InvalidSourceOrDestinationException(String message) {
        super(message);
    }
}
