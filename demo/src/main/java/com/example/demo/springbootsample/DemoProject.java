package com.example.demo.springbootsample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoProject {
	
	@GetMapping
	public String HelloWorld(){
		return "Hello World";
	}
	@GetMapping("/dashboard")
	public String DashBoard(){
		return "LoginSucessFully";
	}
}