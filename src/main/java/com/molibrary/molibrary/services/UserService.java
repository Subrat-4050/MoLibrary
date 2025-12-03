package com.molibrary.molibrary.services;

import com.molibrary.molibrary.models.User;
import com.molibrary.molibrary.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public String register(User user) {

        if (repo.existsByEmail(user.getEmail())) {
            return "Email already exists!";
        }

        repo.save(user);
        return "success";
    }

    public User login(String email, String password) {
        return repo.findByEmailAndPassword(email, password);
    }
}
