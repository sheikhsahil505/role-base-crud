package com.springboot_crud.mapper;

import com.springboot_crud.dtos.CreateUser;
import com.springboot_crud.entity.User;

public class ModelMapper {

	public static User userDtoToUserEntity(CreateUser createUser) {
		User user = new User();

		user.setLastName(createUser.getLastName());
		user.setFirstName(createUser.getFirstName());
		user.setEmail(createUser.getEmail());
		user.setPassword(createUser.getPassword());
		return user;
	}

	public static CreateUser userEntityToCreateUser(User user) {
		CreateUser responseCreateUser = new CreateUser();
		responseCreateUser.setFirstName(user.getFirstName());
		responseCreateUser.setLastName(user.getLastName());
		responseCreateUser.setEmail(user.getEmail());
		return responseCreateUser;
	}

}
