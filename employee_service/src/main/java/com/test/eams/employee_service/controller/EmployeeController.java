package com.test.eams.employee_service.controller;

import java.util.List;

import org.springframework.data.repository.query.Param;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.eams.employee_service.dto.request.CreateEmployeeRequest;
import com.test.eams.employee_service.dto.request.UpdateEmployeeRequest;
import com.test.eams.employee_service.dto.response.EmployeeResponse;
import com.test.eams.employee_service.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	@PostMapping("/create")
	public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody CreateEmployeeRequest request){
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(request));
	}
	
	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<EmployeeResponse>> getAllEmployee(
			@RequestParam(defaultValue = "0") int page, 
			@RequestParam (defaultValue = "10")int size,
			@RequestParam String sortBy,
			@RequestParam String direction){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllEmployees(page,size,sortBy,direction));
	}
	
	@PutMapping("/{employeeId}")
	public ResponseEntity<EmployeeResponse> updateEmployee(
			@Valid @RequestBody UpdateEmployeeRequest request,
			@Valid @PathVariable Long employeeId){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.updateEmployee(employeeId,request));
	}
	
	@GetMapping("/{employeeId}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(
			@Valid @PathVariable Long employeeId){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeById(employeeId));
	}
	
	@DeleteMapping("/{employeeId}")
	public ResponseEntity<String> deleteEmployeeById(@Valid @PathVariable Long employeeId){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.deleteEmployee(employeeId));
	}
	
	@GetMapping("/email/{emailId}")
	public ResponseEntity<EmployeeResponse> getEmployeeByEmail(
			@PathVariable String emailId){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByEmail(emailId));
	}
	
	@GetMapping("/code/{employeeCode}")
	public ResponseEntity<EmployeeResponse> getEmployeeByEmployeeCode(
			@PathVariable String employeeCode){
		return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeByEmployeeCode(employeeCode));
	}
}
