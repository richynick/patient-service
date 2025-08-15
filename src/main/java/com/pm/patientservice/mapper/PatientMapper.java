package com.pm.patientservice.mapper;

import com.pm.patientservice.domain.Patient;
import com.pm.patientservice.dto.PatientRequest;
import com.pm.patientservice.dto.PatientResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PatientMapper {

    public Patient toPatient(PatientRequest patientRequest) {
        if (patientRequest == null) {
            return null;
        }
        return Patient.builder()
                .name(patientRequest.name())
                .email(patientRequest.email())
                .address(patientRequest.address())
                .dateOfBirth(patientRequest.dateOfBirth())
                .registeredDate(LocalDate.now())
                .build();
    }

    public PatientResponse fromPatient(Patient patient) {
        if (patient == null) {
            return null;
        }
        return new PatientResponse(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getDateOfBirth(),
                patient.getRegisteredDate()
        );
    }

    public void updatePatientFromRequest(Patient patient, PatientRequest request) {
        if (patient != null && request != null) {
            patient.setName(request.name());
            patient.setEmail(request.email());
            patient.setAddress(request.address());
            patient.setDateOfBirth(request.dateOfBirth());
        }
    }
}
