package com.anmol.jobtracker.security;

import java.util.Date;
import java.util.HashMap;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.anmol.jobtracker.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	public static String secretkey = "qwertyuioasdfghj23456789zxcvbnm5678ty";
	
	public String generateToken(UserDetails u) {
		HashMap<String, Object>claims = new HashMap<>();
		claims.put("role",u.getAuthorities());
		
		return Jwts.builder()
				.claims(claims)
				.subject(u.getUsername()) 
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 86400000))
				.signWith(getKey())
				.compact();
	}
	private Claims extractClaims(String token) {
	    return Jwts.parser()
	            .verifyWith(getKey())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload();
	}

	public String extractUsername(String token) {
	    return extractClaims(token).getSubject();
	}

	public boolean validateToken(String token, UserDetails userDetails) {
	    String username = extractUsername(token);
	    return username.equals(userDetails.getUsername())
	            && !isTokenExpired(token);
	}

	private boolean isTokenExpired(String token) {
	    return extractClaims(token)
	            .getExpiration()
	            .before(new Date());
	}
	public SecretKey getKey() {
		return Keys.hmacShaKeyFor(secretkey.getBytes());
	}
}
