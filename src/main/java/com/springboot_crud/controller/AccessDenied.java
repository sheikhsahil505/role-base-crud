
package com.springboot_crud.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/access-denied")
public class AccessDenied {

	@GetMapping
	public ResponseEntity<?> accessDenied() {
		return ResponseEntity.status(403)
				.body(Map.of("status", "403", "message", "You are not allowed to access this resource"
				));
	}

}
