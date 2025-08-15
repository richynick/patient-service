package com.pm.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PatientRequest(

        @NotNull(message = "First name is required")
        String name,

        @NotNull(message = "Email is required")
        @Email(message = "Email is not valid")
        String email,

        @NotNull(message = "Address is required")
        String address,

        @NotNull(message = "Date of Birth is required")
        LocalDate dateOfBirth
) {
}
