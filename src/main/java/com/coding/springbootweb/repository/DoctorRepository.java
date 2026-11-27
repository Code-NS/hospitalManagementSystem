package com.coding.springbootweb.repository;

import com.coding.springbootweb.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}