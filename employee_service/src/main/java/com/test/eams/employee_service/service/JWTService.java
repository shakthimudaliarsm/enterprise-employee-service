package com.test.eams.employee_service.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Date;

import javax.crypto.SecretKey;

import org.aspectj.weaver.StandardAnnotation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
	
	@Value("${jwt.secret}")
	private String secretKey;
	
	@Value("${jwt.expiration}")
	private long expiration;
	
	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
	}
	
	private Claims extractClaims(String token) {
		return Jwts.parser().verifyWith(getSigningKey()).build()
		.parseSignedClaims(token).getPayload();
	}
	
	public String extractUsername(String token) {
		Claims claims = extractClaims(token);
		return claims.getSubject();
	}
	
	private Date extractExpiration(String token) {
		Claims claims = extractClaims(token);
		return claims.getExpiration();
	}
	
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).after(new Date());
	}
	
	public boolean isTokenValid(String token, String email) {
		return !isTokenExpired(token) && extractUsername(token).equalsIgnoreCase(email);
	}
	
}
