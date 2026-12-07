package com.securitydemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.securitydemo.dto.RegisterRequest;
import com.securitydemo.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@GetMapping("/")
	public String home() {
	    return "redirect:/login";
	}
	
	@GetMapping("/register") // when we call to register this will call and display registration page
	// RegisterRequest empty object will be create then it will return "register"
	// spring theam leaf will indentify
	// it as a html page and will send the same name html page to browser
	// Model class is used to send data from controller to HTML page. it will take
	// data from controller to HTML
	public String showRegisterPage(Model model) {
		model.addAttribute("registerRequest", new RegisterRequest());
		return "register";
	}

	@PostMapping("/register")
	// @Valid is used to validate
	// @ModelAttribute is used bind form data to java object
	// BindingResult it will hold all the errors during validation using @Valid
	// through Model these errors will be display on browser html using theamleaf
	public String registerUser(@Valid @ModelAttribute RegisterRequest registerRequest, BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			return "register";
		}

		try {
			authService.register(registerRequest);
			return "redirect:/login?registered";

		} catch (RuntimeException e) {
			model.addAttribute("error", e.getMessage());
			return "register";
		}
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "login";
	}

	@GetMapping("/dashboard")
	public String showDashboard() {
		return "dashboard";
	}
}
