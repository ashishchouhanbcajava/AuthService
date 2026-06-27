package com.AuthService.AuthService.Configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.AuthService.AuthService.Beans.AuthUser;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Configuration
@EnableWebSecurity
public class AuthConfig {
	private static final String SECRET = "mySecretKeymySecretKeymySecretKey";
	private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
		return http.build();
	}

	public String generateToken(AuthUser user) {

		return Jwts.builder().setSubject(user.getUsername()) // userId
				.claim("username", user.getUsername()).claim("role", user.getRoles()).setIssuedAt(new java.util.Date())
				.setExpiration(new java.util.Date(System.currentTimeMillis() + EXPIRATION))
				.signWith(Keys.hmacShaKeyFor(SECRET.getBytes()), SignatureAlgorithm.HS256).compact();
	}
	
	

}
