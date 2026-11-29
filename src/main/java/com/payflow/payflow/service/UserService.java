package com.payflow.payflow.service;

import com.payflow.payflow.entity.User;
import com.payflow.payflow.exception.DuplicateEmailException;
import com.payflow.payflow.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String name, String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }

        String passwordHash = passwordEncoder.encode(password);

        User user = new User(name, email, passwordHash);

        return userRepository.save(user);
    }
}
