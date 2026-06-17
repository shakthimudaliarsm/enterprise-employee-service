package com.test.eams.employee_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.test.eams.employee_service.dto.request.CreateEmployeeRequest;
import com.test.eams.employee_service.dto.request.UpdateEmployeeRequest;
import com.test.eams.employee_service.dto.response.EmployeeResponse;
import com.test.eams.employee_service.entity.Employee;
import com.test.eams.employee_service.entity.EmployeeStatus;
import com.test.eams.employee_service.exception.EmployeeAlreadyExistsException;
import com.test.eams.employee_service.exception.EmployeeNotFoundException;
import com.test.eams.employee_service.repository.EmployeeRepository;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
	
	private final EmployeeRepository employeeRepository;
	
	@Override
	public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
		//employeeRepository.save(re)
		
		if(employeeRepository.existsByEmail(request.getEmail()))
			throw new EmployeeAlreadyExistsException("Employee already exists with same email id");
		
		
		Employee employee = Employee.builder()
				.firstName(request.getFirstName())
				.lastName(request.getLastName())
				.email(request.getEmail())
				.phoneNumber(request.getPhoneNumber())
				.department(request.getDepartment())
				.designation(request.getDesignation())
				.joiningDate(request.getJoiningDate())
				.employeeCode("EMP"+System.currentTimeMillis())
				.employeeStatus(EmployeeStatus.Active)
				.build();
		Employee savedEmp =  employeeRepository.save(employee);
		
		return mapToResponse(savedEmp);
		
	}

	@Override
	public List<EmployeeResponse> getAllEmployees(int page, int size, String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc")?
				Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		
		Pageable pageable =  PageRequest.of(page, size, sort);
		
		
		
		Page<Employee> listOfEmployees = employeeRepository.findAll(pageable);
		List<EmployeeResponse> listOfEmployeeResponses = new ArrayList<>();
		for(Employee employee : listOfEmployees) {
			listOfEmployeeResponses.add(mapToResponse(employee));
		}
		return listOfEmployeeResponses;
	}

	@Override
	public EmployeeResponse getEmployeeById(Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(()->new EmployeeNotFoundException("Employee not found"));
		
		
		return mapToResponse(employee);
	}

	@Override
	public EmployeeResponse updateEmployee(Long employeeId, UpdateEmployeeRequest request) {
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));	
		
		if (!employee.getEmail().equals(request.getEmail())
	            && employeeRepository.existsByEmail(request.getEmail())) {
	        throw new EmployeeAlreadyExistsException(
	                "Employee already exists with same email id");
	    }
		
		employee.setFirstName(request.getFirstName());
		employee.setLastName(request.getLastName());
		employee.setEmail(request.getEmail());
		employee.setPhoneNumber(request.getPhoneNumber());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());
		employee.setJoiningDate(request.getJoiningDate());
		
		Employee savedEmployee = employeeRepository.save(employee);
		return mapToResponse(savedEmployee);		
	}

	@Override
	public String deleteEmployee(Long employeeId) {
		employeeRepository.findById(employeeId)
				.orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));	
		employeeRepository.deleteById(employeeId);
		return "Employee deleted successfully";
	}
	
	private EmployeeResponse mapToResponse(Employee employee) {
		return EmployeeResponse.builder()
				.id(employee.getId())
				.firstName(employee.getFirstName())
				.lastName(employee.getLastName())
				.email(employee.getEmail())
				.phoneNumber(employee.getPhoneNumber())
				.department(employee.getDepartment())
				.designation(employee.getDesignation())
				.joiningDate(employee.getJoiningDate())
				.employeeCode(employee.getEmployeeCode())
				.employeeStatus(employee.getEmployeeStatus()).build();
	}

	@Override
	public EmployeeResponse getEmployeeByEmail(String email) {
		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(()-> new EmployeeNotFoundException(email+" employee not found with this email"));
		
		return mapToResponse(employee);
	}

	@Override
	public EmployeeResponse getEmployeeByEmployeeCode(String employeeCode) {
		Employee employee = employeeRepository.findByEmployeeCode(employeeCode)
				.orElseThrow(()-> new EmployeeNotFoundException(employeeCode +"not found"));
		return mapToResponse(employee);
	}

}
