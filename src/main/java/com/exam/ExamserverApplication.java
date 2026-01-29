package com.exam;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.exam.model.Role;
import com.exam.model.User;
import com.exam.model.UserRole;
import com.exam.services.UserService;

@SpringBootApplication
public class ExamserverApplication<E> implements CommandLineRunner {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(ExamserverApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		System.out.println("starting code ..");
//
//		User user = new User();
//		user.setFirstName("Rajeev");
//		user.setLastName("Ranjan");
//		user.setUsername("IAmRajee8400");
//		user.setPassword("Password@8400");
//		user.setEmail("rajeev@gmail.com");
//		user.setProfile("user.png");
//
//		Role role1 = new Role();
//		role1.setRoleId(113L);
//		role1.setRoleName("ADMIN");
//
//		Set<UserRole> userRoleSet = new HashSet<>();
//
//		UserRole userRole = new UserRole();
//		userRole.setRole(role1);
//		userRole.setUser(user);
//
//		userRoleSet.add(userRole);
//
//		User user1 = this.userService.createuser(user, userRoleSet);
//		System.out.println(user1.getUsername());

	}

}
