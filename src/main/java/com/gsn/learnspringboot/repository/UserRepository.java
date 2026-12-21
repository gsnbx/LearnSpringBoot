package com.gsn.learnspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gsn.learnspringboot.entity.User;

public interface UserRepository extends JpaRepository<User, Long>	{

}
