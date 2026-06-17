package com.test.eams.employee_service.dto.response;

import java.time.LocalDate;

import com.test.eams.employee_service.entity.EmployeeStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class EmployeeResponse {
	private Long id;
	
	private String employeeCode;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String phoneNumber;
	
	private String department;
	
	private String designation;
	
	private LocalDate joiningDate;
	
	@Enumerated(EnumType.STRING)
	private EmployeeStatus employeeStatus;
}
