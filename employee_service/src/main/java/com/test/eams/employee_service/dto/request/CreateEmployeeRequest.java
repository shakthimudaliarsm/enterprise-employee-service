package com.test.eams.employee_service.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class CreateEmployeeRequest {
	@NotBlank(message="First Name is mandatory")
	private String firstName;
	@NotBlank(message="Last Name is mandatory")
	private String lastName;
	@Email
	@NotBlank(message="Email is mandatory")
	private String email;
	@Pattern(regexp = "^[0-9]{10}$",
	         message = "Phone number must be 10 digits")
	@NotBlank(message="Phone Number is mandatory")
	private String phoneNumber;
	@NotBlank(message="Department is mandatory")
	private String department;
	@NotBlank(message="Designation is mandatory")
	private String designation;
	@NotNull(message="Joining Date is mandatory")
	private LocalDate joiningDate;
	@NotNull(message="User Id is mandatory")
	private Long userId;
}
