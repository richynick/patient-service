package com.pm.patientservice.controller;

import com.pm.patientservice.dto.PatientRequest;
import com.pm.patientservice.dto.PatientResponse;
import com.pm.patientservice.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public ResponseEntity<PatientResponse> createPatient(@RequestBody @Valid PatientRequest request){
        return ResponseEntity.ok(service.createPatient(request));
    }

    @GetMapping("/{patient-id}")
    public ResponseEntity<PatientResponse> findById(@PathVariable("patient-id") UUID patientId){
        return ResponseEntity.ok(service.findById(patientId));
    }

    @GetMapping
    public ResponseEntity<List<PatientResponse>> findAll(){
        return ResponseEntity.ok(service.findAllPatient());
    }

    @PutMapping("/{patient-id}")
    public ResponseEntity<PatientResponse> updatePatient(
            @PathVariable("patient-id") UUID patientId,
            @RequestBody @Valid PatientRequest request){
        return ResponseEntity.ok(service.updatePatient(patientId, request));
    }
}
