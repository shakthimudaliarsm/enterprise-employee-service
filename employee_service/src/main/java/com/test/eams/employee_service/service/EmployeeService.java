package com.test.eams.employee_service.service;

import java.util.List;

import com.test.eams.employee_service.dto.request.CreateEmployeeRequest;
import com.test.eams.employee_service.dto.request.UpdateEmployeeRequest;
import com.test.eams.employee_service.dto.response.EmployeeResponse;

public interface EmployeeService {
	EmployeeResponse createEmployee(CreateEmployeeRequest request);
	List<EmployeeResponse> getAllEmployees(int page, int size, String sortBy, String direction);
	EmployeeResponse getEmployeeById(Long employeeId);
	EmployeeResponse updateEmployee(Long employeeId,UpdateEmployeeRequest request);
	String deleteEmployee(Long employeeId);
	EmployeeResponse getEmployeeByEmail(String email);
	EmployeeResponse getEmployeeByEmployeeCode(String employeeCode);
}
