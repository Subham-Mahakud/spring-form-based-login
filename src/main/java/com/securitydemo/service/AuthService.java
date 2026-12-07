package com.securitydemo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.securitydemo.dto.RegisterRequest;
import com.securitydemo.entity.User;
import com.securitydemo.enums.Role;
import com.securitydemo.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository repository;
	private final PasswordEncoder encoder;

	public void register(@Valid RegisterRequest request) {

		if (repository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already registered!");
		}

		User user = User.builder().name(request.getName()).email(request.getEmail())
				.password(encoder.encode(request.getPassword())).role(Role.USER).build();

		repository.save(user);
	}

}
