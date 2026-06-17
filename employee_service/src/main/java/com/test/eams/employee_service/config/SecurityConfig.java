package com.test.eams.employee_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.test.eams.employee_service.security.JWTAuthenticationFilter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	private final JWTAuthenticationFilter jwtAuthenticationFilter;
	
	public SecurityConfig(JWTAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		return httpSecurity.csrf(AbstractHttpConfigurer::disable)
				.sessionManagement(
				session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.exceptionHandling(
					ex->ex.authenticationEntryPoint((req,res,e)->
					res.sendError(HttpServletResponse.SC_UNAUTHORIZED)
						)
				)	
		.authorizeHttpRequests(auth-> 
		auth.requestMatchers("/api/v1/employees/**","/api/v1/employees")
		.hasRole("ADMIN")
	.anyRequest().authenticated()
		)
		.addFilterBefore(jwtAuthenticationFilter,
				UsernamePasswordAuthenticationFilter.class)
		.build();
		
		
	}
}
