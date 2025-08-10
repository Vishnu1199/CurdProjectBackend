package com.example.demo.springbootsample;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import com.example.demo.springbootsample.service.CustomUserDetailService;
import com.example.demo.springbootsample.springsecure.JwtFilter;

@Component
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private JwtFilter jwtfilter;
    
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(authz->authz
		.requestMatchers(HttpMethod.POST,"/api/users/").permitAll()
		
		.requestMatchers("/api/users/**").permitAll()
		.requestMatchers("/").permitAll()
		.anyRequest().permitAll()
				)
		
		.formLogin(form->form.permitAll().defaultSuccessUrl("/dashboard"))
		.csrf(csrf->csrf.disable())
		.sessionManagement(sess->sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class)
		;
		
		return http.build();
		
	}
	
	@Bean
	public UserDetailsService userDeatilService() {
		/*
		 * UserDetails user=User.withUsername("Alice")
		 * .password(passwordencoder.encode("user123")) .roles("USER") .build();
		 * 
		 * UserDetails admin=User.withUsername("Admin")
		 * .password(passwordencoder.encode("admin123")) .roles("ADMIN") .build();
		 * 
		 * return new InMemoryUserDetailsManager(user,admin);
		 */
		
		return new CustomUserDetailService();
		
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider= new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDeatilService());
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager autheticationManager() {
		return new ProviderManager(List.of(authenticationProvider()));
	}
}
