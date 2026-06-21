package com.anmol.jobtracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.anmol.jobtracker.dto.AuthResponse;
import com.anmol.jobtracker.dto.LoginRequest;
import com.anmol.jobtracker.dto.RegisterRequest;
import com.anmol.jobtracker.entity.User;
import com.anmol.jobtracker.repository.UserRepository;
import com.anmol.jobtracker.security.CustomUserDetailService;
import com.anmol.jobtracker.security.JwtService;

@Service
public class UserService {
	private UserRepository userRepository;
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	private AuthenticationManager authenticationManager;
	private JwtService jwtService;
	private CustomUserDetailService customUserDetailService;
	
	public UserService(CustomUserDetailService customUserDetailService,UserRepository userRepository,AuthenticationManager authenticationManager,JwtService jwtService){
		this.userRepository = userRepository;
		this.bCryptPasswordEncoder =  new BCryptPasswordEncoder();
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
		this.customUserDetailService = customUserDetailService;
	}
	
	public AuthResponse register(RegisterRequest request) {
		
		if(userRepository.existsByEmail(request.getEmail())){
			throw new RuntimeException("User Already Exists");
		}
		
		User user = new User();
		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
		user.setRole("ROLE_USER");		
		
		userRepository.save(user);
		
		return new AuthResponse(
				"Registration Successful",
				user.getEmail(),
				user.getFullName()
		);
	}
	
	public String login(LoginRequest request){
		Authentication auth = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));
		
		if(auth.isAuthenticated()) {
			UserDetails user = customUserDetailService.loadUserByUsername(request.getEmail());
			return jwtService.generateToken(user);
		}else
			return "Invalid Credentials";	
	}
	
	public List<AuthResponse>getUsers(){
		List<User>users = userRepository.findAll();
		List<AuthResponse>userss = new ArrayList<>();
		for(User u : users) {
			userss.add(new AuthResponse("User :- ",u.getEmail(),u.getFullName()));
		}
		return userss;
	}
}
