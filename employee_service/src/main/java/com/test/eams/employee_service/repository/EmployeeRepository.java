package com.test.eams.employee_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.eams.employee_service.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	boolean existsByEmail(String email);
	Optional<Employee> findByEmail(String email);
	Optional<Employee> findByEmployeeCode(String employeeCode);
}
