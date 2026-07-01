package com.sparta.jpaadvance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sparta.jpaadvance.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByName(String username); //동적으로 해당 데이터(메서드이름) 줄라면 parameter 값 줘야함
}
