package com.pm.patientservice.service;

import com.pm.patientservice.domain.Patient;
import com.pm.patientservice.dto.PatientRequest;
import com.pm.patientservice.dto.PatientResponse;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import com.pm.patientservice.kafka.KafkaProducer;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper mapper;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final KafkaProducer kafkaProducer;


    public PatientResponse createPatient(PatientRequest request) {

        if(patientRepository.existsByEmail(request.email())){
            throw new IllegalArgumentException(format("Patient with email %s already exists", request.email()));
        }
        var patient = patientRepository.save(mapper.toPatient(request));
        billingServiceGrpcClient.createBillingAccount(patient.getId().toString(), patient.getName(), patient.getEmail());

        kafkaProducer.sendEvent(patient);
        return mapper.fromPatient(patient);
    }

    public PatientResponse findById(UUID patientId) {
        return patientRepository.findById(patientId)
                .map(mapper::fromPatient)
                .orElseThrow(() -> new PatientNotFoundException(format("Patient not found with ID: %s", patientId)));
    }

    public List<PatientResponse> findAllPatient() {
        return patientRepository.findAll()
                .stream()
                .map(mapper::fromPatient)
                .collect(Collectors.toList());
    }

    public PatientResponse updatePatient(UUID patientId, PatientRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(format("Patient not found with ID: %s", patientId)));

        if(patientRepository.existsByEmailAndIdNot(request.email(), patientId)){
            throw new IllegalArgumentException(format("Patient with email %s already exists", request.email()));
        }
        mapper.updatePatientFromRequest(patient, request);
        var updatedPatient = patientRepository.save(patient);
        return mapper.fromPatient(updatedPatient);
    }
}
