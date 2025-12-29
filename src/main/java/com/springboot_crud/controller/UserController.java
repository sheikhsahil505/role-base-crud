package com.springboot_crud.controller; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot_crud.dtos.CreateUser; 
import com.springboot_crud.service.UserService;

@RestController
@RequestMapping("api/user")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;

	}

	@PostMapping
	public ResponseEntity<?> createUser(@RequestBody CreateUser createUser) {
		return ResponseEntity.ok(userService.createUser(createUser));
	}

	
}
