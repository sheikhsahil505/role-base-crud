package com.springboot_crud.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot_crud.entity.Role;
@Repository
public interface RoleRepositoy  extends JpaRepository<Role, Long>{

	Optional<Role> findByName(String name);
}
