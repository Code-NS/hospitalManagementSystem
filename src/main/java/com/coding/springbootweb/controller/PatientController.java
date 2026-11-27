package com.coding.springbootweb.controller;

import com.coding.springbootweb.dto.BloodGroupStats;
import com.coding.springbootweb.dto.CPatientInfo;
import com.coding.springbootweb.entity.Patient;
import com.coding.springbootweb.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @GetMapping("/info")
    public ResponseEntity<List<CPatientInfo>> getPatientsInfo() {
        return ResponseEntity.ok(patientService.getAllPatientsConcreteInfo());
    }

    @GetMapping("/blood-group-stats")
    public ResponseEntity<List<BloodGroupStats>> getBloodGroupStats() {
        return ResponseEntity.ok(patientService.getBloodGroupStats());
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        Patient created = patientService.createPatient(patient);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
