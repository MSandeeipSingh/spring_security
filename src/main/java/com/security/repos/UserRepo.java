package com.security.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.entity.UserSecurity;

public interface UserRepo extends JpaRepository<UserSecurity, Long> {
	
	public UserSecurity findByEmail(String email);

}
