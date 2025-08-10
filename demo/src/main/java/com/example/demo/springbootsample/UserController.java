package com.example.demo.springbootsample;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("api/users")
public class UserController {
	
	@Autowired
	private UserRepository userrepository;
	
	@Autowired
	private PasswordEncoder passwordencoder;
	//CRUD Operations
	

	//Read
	@GetMapping
	public List<UserEntity> getUser(){
		 List<UserEntity> users = userrepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
		    System.out.println("Fetched users: " + users);
		    return users;
	}
	
	//Create
	
	@PostMapping
	public UserEntity createuser(@RequestBody UserEntity user){
		user.setPassword(passwordencoder.encode(user.getPassword()));
		return userrepository.save(user);
	
	}	

	//Get single name
	
	@GetMapping("/name/{name}")
	public UserEntity getUserbyName(@PathVariable String name){
		return userrepository.findByname(name).orElseThrow(()-> new ResourceNotFoundException("User not found for the name:"+name));
		

	}
	
	  //Get single id
	  
	  @GetMapping("/id/{id}") public UserEntity getUserbyId(@PathVariable Long id){
	  return userrepository.findById(id).orElseThrow(()-> new
	  ResourceNotFoundException("User not found for the id:"+id));
	  
	  }
	 
	


	
	//Update
	@PutMapping("/{id}")
	public UserEntity userupdate(@RequestBody UserEntity user,@PathVariable Long id){
		UserEntity userdata=userrepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found for the id:"+id));
		
		userdata.setName(user.getName());
		userdata.setEmail(user.getEmail());
		userdata.setUsername(user.getUsername());
		return userrepository.save(userdata);
	}
	
	//ResponseEntity<?> -> ? is Generic Type
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id){
		UserEntity userdata=userrepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found for the id:"+id));
		userrepository.delete(userdata);
		return ResponseEntity.ok().build();
	}

}

