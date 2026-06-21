package com.anmol.jobtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anmol.jobtracker.dto.AuthResponse;
import com.anmol.jobtracker.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	private UserService userService;
	 
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<AuthResponse>>getAllUsers(){
		return ResponseEntity.ok(userService.getUsers());
	}
}
