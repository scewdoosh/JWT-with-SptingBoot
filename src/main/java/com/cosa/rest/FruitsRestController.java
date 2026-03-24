package com.cosa.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cosa.dao.IFruitsRepo;
import com.cosa.model.Fruits;
import com.cosa.service.JWTTokenService;

@RestController
public class FruitsRestController {
	
	@Autowired
	private AuthenticationProvider ap;
	
	@Autowired
	private IFruitsRepo repo;
	
	@Autowired
	private JWTTokenService jwtservice;
	
	
	@GetMapping("/test")
	public String test() {
		return "test successfull";
	}
	
	@PostMapping("/add-fruit")
	public Fruits addFruit(@RequestBody Fruits fruit) {
		BCryptPasswordEncoder bcp = new BCryptPasswordEncoder(12);
		System.out.println(fruit);
		String pass = fruit.getPassword();
		fruit.setPassword(bcp.encode(pass));
		return repo.save(fruit);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Fruits fruit) {
		Authentication auth = ap.authenticate(new UsernamePasswordAuthenticationToken(fruit.getName(),fruit.getPassword()));			
		if(auth.isAuthenticated()) {
			String jwt =  jwtservice.generateToken(fruit.getName());
			System.out.println(jwt);
			return jwt;
		}
		return "not validate user";
	}
}
