
package com.booking.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.booking.entity.User;
import com.booking.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create Account
    public User createAccount(User user) {

        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    // Login
    public String login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return "Invalid Username or Password";
        }

        if (passwordEncoder.matches(password, user.getPassword())) {
            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}
