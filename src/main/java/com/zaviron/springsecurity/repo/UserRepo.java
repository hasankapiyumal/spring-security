package com.zaviron.springsecurity.repo;

import com.zaviron.springsecurity.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
  Users findByUsername(String username);
}
