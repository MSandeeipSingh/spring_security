package com.security.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.entity.UserSecurity;
import com.security.repos.UserRepo;

@Service
public class UserService implements UserDetailsService{
	
	
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private BCryptPasswordEncoder pwdencode;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		UserSecurity user=userRepo.findByEmail(email);
		return new User(user.getEmail(),user.getPwd(),Collections.emptyList());
	}
	
	
	
	public boolean saveCustomer(UserSecurity user) {
		//encoding pwd from user form before saving into db. encode pwd set back to useer entity.
		String encpwd=pwdencode.encode(user.getPwd());
		user.setPwd(encpwd);
		 
		
		UserSecurity sec=userRepo.save(user);
		return sec.getUid()!=null;
	}
	
	
	
	

}
