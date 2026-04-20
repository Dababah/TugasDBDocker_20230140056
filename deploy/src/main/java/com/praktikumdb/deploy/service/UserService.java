package com.praktikumdb.deploy.service;

import com.praktikumdb.deploy.model.User;
import com.praktikumdb.deploy.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;



    public User updateUser(String id, User request) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            existingUser.setName(request.getName());
            existingUser.setNim(request.getNim());
            return userRepository.save(user);
        }
        return null;
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
