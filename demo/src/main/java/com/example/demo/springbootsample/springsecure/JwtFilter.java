package com.example.demo.springbootsample.springsecure;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.springbootsample.service.CustomUserDetailService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtutil;
	
	@Autowired
	CustomUserDetailService curomeservice;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String authheader=request.getHeader("Authorization");
		
		if(authheader == null || !authheader.startsWith("Bearer")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String token=authheader.substring(7);
		
		try {
			String username=jwtutil.extactUsername(token);
			if(username!=null && SecurityContextHolder.getContext().getAuthentication() == null) {
				UserDetails userdetails=curomeservice.loadUserByUsername(username);
			if(jwtutil.VaildateToken(token, userdetails)) {
				UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userdetails.getUsername()
						,userdetails.getPassword(),userdetails.getAuthorities());
				authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}
			
			}
			
		}catch(Exception e) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
			
		}
		
		filterChain.doFilter(request, response);
		
	}

}
