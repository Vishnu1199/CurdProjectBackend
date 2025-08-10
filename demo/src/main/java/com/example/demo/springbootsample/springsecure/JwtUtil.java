package com.example.demo.springbootsample.springsecure;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private static final String SECRTE_KEY_STRING="Mw6n9fLrXPoCcMU8wJclqFkvvLAhYbgK";
	
	private static final SecretKey SECRETE_KEY= Keys.hmacShaKeyFor(SECRTE_KEY_STRING.getBytes());
	
	public String generateToken(UserDetails userDetails) {
		return Jwts.builder().subject(userDetails.getUsername())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() +1000 *60 *60))
				.signWith(SECRETE_KEY, Jwts.SIG.HS256)
				.compact()
				;
	}
	
	public boolean VaildateToken(String token,UserDetails userdetails) {
		return extactUsername(token).equals(userdetails.getUsername());
	}
	
	public String extactUsername(String token) {
		return Jwts.parser().verifyWith(SECRETE_KEY)
		.build()
		.parseSignedClaims(token)
		.getPayload()
		.getSubject();
	}
	
}
