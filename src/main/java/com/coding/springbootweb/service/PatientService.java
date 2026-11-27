package com.coding.springbootweb.service;

import com.coding.springbootweb.dto.BloodGroupStats;
import com.coding.springbootweb.dto.CPatientInfo;
import com.coding.springbootweb.entity.Patient;
import com.coding.springbootweb.exception.ResourceNotFoundException;
import com.coding.springbootweb.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
    }

    public List<BloodGroupStats> getBloodGroupStats() {
        return patientRepository.getBloodGroupStats();
    }

    public List<CPatientInfo> getAllPatientsConcreteInfo() {
        return patientRepository.getAllPatientsInfoConcrete();
    }

    @Transactional
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Transactional
    public Patient updatePatientName(Long patientId, String name) {
        Patient patient = getPatientById(patientId);
        patient.setName(name);
        return patientRepository.save(patient);
    }

    @Transactional
    public void testPatientTransaction() {
        Patient p1 = patientRepository.findById(1L).orElseThrow();
        Patient p2 = patientRepository.findById(1L).orElseThrow();
        System.out.println(p1 + "  " + p2);
        System.out.println(p1 == p2);
        p1.setName("Random Name");
    }

    @Transactional
    public void deletePatient(Long patientId) {
        patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        patientRepository.deleteById(patientId);
    }

}
