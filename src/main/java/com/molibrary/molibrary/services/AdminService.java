package com.molibrary.molibrary.services;

import com.molibrary.molibrary.models.Admin;
import com.molibrary.molibrary.repositories.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    public boolean authenticate(String username, String password) {
        Optional<Admin> admin = repo.findByUsername(username);
        return admin.isPresent() && admin.get().getPassword().equals(password);
    }

    public Admin save(Admin admin) {
        return repo.save(admin);
    }
}
