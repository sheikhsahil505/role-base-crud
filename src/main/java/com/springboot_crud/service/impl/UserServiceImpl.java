package com.springboot_crud.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springboot_crud.dtos.CreateUser;
import com.springboot_crud.entity.Role;
import com.springboot_crud.entity.User;
import com.springboot_crud.exception.EmailAlreadyExistsException;
import com.springboot_crud.exception.ResourceNotFoundException;
import com.springboot_crud.mapper.ModelMapper;
import com.springboot_crud.repository.RoleRepositoy;
import com.springboot_crud.repository.UserRepository;
import com.springboot_crud.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final RoleRepositoy roleRepositoy;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepository, RoleRepositoy roleRepositoy,
			PasswordEncoder passwordEncoder) {
		this.roleRepositoy = roleRepositoy;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public CreateUser createUser(CreateUser createUser) {
		 userRepository.findByEmail(createUser.getEmail())
	        .ifPresent(user -> {
	            throw new EmailAlreadyExistsException("Email already exists: " + createUser.getEmail());
	        });

			
		User userEntity = ModelMapper.userDtoToUserEntity(createUser);
		userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
		Role role = roleRepositoy.findByName(createUser.getRole().toUpperCase())
				.orElseThrow(() -> new ResourceNotFoundException("Role not Found"));
		userEntity.setRole_id(role);
		User userDto = userRepository.save(userEntity);
		return ModelMapper.userEntityToCreateUser(userDto);

	}

	@Override
	public List<CreateUser> findAll() { 
		List<User> list = userRepository.findAll();
		List<CreateUser> userList = new ArrayList<>();
		for(User user :list) {
			userList.add(ModelMapper.userEntityToCreateUser(user));
		}
		return userList;
	}
	
	

}
