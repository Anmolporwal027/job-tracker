package com.anmol.jobtracker.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.anmol.jobtracker.entity.User;
import com.anmol.jobtracker.repository.UserRepository;

@Service
public class CustomUserDetailService implements UserDetailsService{
	
	private UserRepository userRepository;
	
	public CustomUserDetailService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usernot exists"));
		
		return new org.springframework.security.core.userdetails.User(
					user.getEmail(),
					user.getPassword(),
					List.of(new SimpleGrantedAuthority(user.getRole()))
				);
	}
}
