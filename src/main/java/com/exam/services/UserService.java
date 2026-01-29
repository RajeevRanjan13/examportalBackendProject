package com.exam.services;

import java.util.Set;

import com.exam.model.User;
import com.exam.model.UserRole;

public interface UserService {
	
	// create user
	public User createuser(User user, Set<UserRole> userRoles) throws Exception;
	
	public User getUser(String username);
}
