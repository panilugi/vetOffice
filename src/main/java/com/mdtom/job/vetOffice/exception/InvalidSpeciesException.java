package com.mdtom.job.vetOffice.exception;

public class InvalidSpeciesException extends RuntimeException {

    private final String invalidValue;
    public InvalidSpeciesException(String invalidValue) {
        super("Invalid species value: " + invalidValue);
        this.invalidValue = invalidValue;
    }

    public String getInvalidValue() {
        return invalidValue;
    }

}