package com.security.restcontroller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.security.entity.UserSecurity;
import com.security.service.UserService;

@RestController
public class UserRestController {
	@Autowired
	private UserService userservice;
	@Autowired
	private AuthenticationManager authManager;

	@GetMapping("/hello")
	public String hello() {
		return "Hello, Secured World!";
	}

	@GetMapping("/greet")
	public String greet() {
		return "Have A Great Day-Secured API !";
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody UserSecurity user){
		UsernamePasswordAuthenticationToken token=
				new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPwd());
		
		    // this will verify login details valid or not
		     Authentication authenticate= authManager.authenticate(token);
		boolean status=authenticate.isAuthenticated();
		if(status){
			return new ResponseEntity<String>("Welcome ",HttpStatus.OK);
		}else {
			return new ResponseEntity<String>("Failed ",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	

	@PostMapping("/save")
	public ResponseEntity<String> getFormData(@RequestBody UserSecurity user) {
		boolean save = userservice.saveCustomer(user);
		if (save) {
			return new ResponseEntity<String>("User record saved", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>("Failed", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}//
