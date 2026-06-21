package com.anmol.jobtracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.anmol.jobtracker.dto.AuthResponse;
import com.anmol.jobtracker.dto.LoginRequest;
import com.anmol.jobtracker.dto.RegisterRequest;
import com.anmol.jobtracker.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	private UserService userService;
	
	public AuthController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest request){
		return ResponseEntity.ok(userService.register(request));
	}
	
	@PostMapping("/login")
	public ResponseEntity<String>login(@RequestBody LoginRequest request){
		return ResponseEntity.ok(userService.login(request));
	}
}
