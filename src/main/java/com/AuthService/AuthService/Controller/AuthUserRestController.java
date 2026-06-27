package com.AuthService.AuthService.Controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AuthService.AuthService.Beans.AuthUser;
import com.AuthService.AuthService.Configurations.AuthConfig;
import com.AuthService.AuthService.Service.AuthService;

import jakarta.validation.constraints.NotNull;

@RequestMapping("/auth")
@RestController
public class AuthUserRestController {

	@Autowired
	private AuthService authService;

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private AuthConfig authConfig;

	@PostMapping("/register")
	public ResponseEntity<?> register(@NotNull @RequestBody AuthUser authUser) {
		System.out.println("in the authservice register ");
		authUser.setCreatedAt(LocalDate.now());
		authUser.setEnabled(true);
		authUser.setRoles(Set.of("USER", "Dummy"));

		authUser.setPassword(encoder.encode(authUser.getPassword()));

		if (authUser.getUsername().contains("admin")) {

			authUser.setRoles(Set.of("ADMIN"));
		}

		AuthUser user = authService.save(authUser);
		if (user != null) {
			return ResponseEntity.ok(user);

		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@NotNull @RequestBody AuthUser authUser) {

		AuthUser user = authService.loginCheck(authUser);
		if (user != null) {

			String token = authConfig.generateToken(user);
			System.out.println("generated token : " + token);
			Map<String, Object> response = new HashMap<>();
			response.put("token", token);
			response.put("userId", user.getId());
			response.put("username", user.getUsername());
			response.put("role", user.getRoles());
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

}
