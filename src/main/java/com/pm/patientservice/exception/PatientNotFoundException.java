package com.pm.patientservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PatientNotFoundException extends RuntimeException {


    private String message;

    public PatientNotFoundException(String message) {
        super(message);
        this.message = message;
    }

    public String getMsg() {
        return message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
