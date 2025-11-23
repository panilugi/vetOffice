package com.mdtom.job.vetOffice.exception;

import com.mdtom.job.vetOffice.enums.SpeciesEnum;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Hidden //cuz swagger bug
@ControllerAdvice(basePackages = "com.mdtom.job.vetOffice.controller")
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidSpeciesException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidSpecies(InvalidSpeciesException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", ex.getMessage());
        error.put("invalidValue", ex.getInvalidValue());
        error.put("allowedValues", Arrays.toString(SpeciesEnum.values()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
