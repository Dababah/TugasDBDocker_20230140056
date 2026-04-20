package com.praktikumdb.deploy.repository;

import com.praktikumdb.deploy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
