package com.molibrary.molibrary.repositories;

import com.molibrary.molibrary.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
    User findByEmailAndPassword(String email, String password);

}
