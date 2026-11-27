package com.coding.springbootweb.repository;

import com.coding.springbootweb.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}