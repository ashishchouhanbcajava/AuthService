package com.AuthService.AuthService.Service;

import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.AuthService.AuthService.Beans.AuthUser;
import com.AuthService.AuthService.Repository.AuthUserRepository;

@Service
public class AuthService {

	@Autowired
	private AuthUserRepository authUserRepository;

	@Autowired
	private PasswordEncoder decoder;

	public AuthUser save(AuthUser user) {
		return authUserRepository.save(user);
	}

	public List<AuthUser> getAll() {
		return authUserRepository.findAll();
	}

	public AuthUser getUser(Long id) {
		return authUserRepository.findById(id).get();
	}

	public boolean delete(Long id) {
		if (authUserRepository.findById(id) != null) {
			authUserRepository.deleteById(id);
			return true;
		}
		return false;
	}

	public AuthUser loginCheck(@NotNull AuthUser authUser) {

		AuthUser user = authUserRepository.findByUsername(authUser.getUsername());

		if (user == null) {
			throw new RuntimeException("User not found");
		}

		boolean matches = decoder.matches(authUser.getPassword(), user.getPassword());
		if (!matches) {
			throw new RuntimeException("Invalid credentials");
		}
		return user;
	}
}
