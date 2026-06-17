package com.test.eams.employee_service.security;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.test.eams.employee_service.service.JWTService;
import com.test.eams.employee_service.entity.Employee;
import com.test.eams.employee_service.repository.EmployeeRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JWTService jwtService;
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		System.out.println("JWT Filter Executed");
		String authHeader =request.getHeader("Authorization");
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String authToken = authHeader.substring(7);
		
		String userEmail = jwtService.extractUsername(authToken);
		
		Optional<Employee> employee = employeeRepository.findByEmail(userEmail);
		if(employee.isPresent() && SecurityContextHolder.getContext().getAuthentication() == null) {
			System.out.println("Authentication Set");
			UsernamePasswordAuthenticationToken token = new
					UsernamePasswordAuthenticationToken(employee.get().getEmail(),
							null, List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
			SecurityContextHolder.getContext().setAuthentication(token);
		}
		filterChain.doFilter(request, response);
	}

}
