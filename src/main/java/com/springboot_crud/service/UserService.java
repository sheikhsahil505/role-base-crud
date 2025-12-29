package com.springboot_crud.service; 

import java.util.List;

import com.springboot_crud.dtos.CreateUser;

public interface UserService {

	CreateUser createUser(CreateUser createUser);
	
	List<CreateUser> findAll();
	
	
}
