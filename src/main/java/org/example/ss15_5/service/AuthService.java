package org.example.ss15_5.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final Map<String, String> users = new ConcurrentHashMap<>();

    public AuthService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public boolean register(String username, String password) {
        String encodedPassword = passwordEncoder.encode(password);
        return users.putIfAbsent(username, encodedPassword) == null;
    }

    public boolean login(String username, String password) {
        String encodedPassword = users.get(username);
        return encodedPassword != null && passwordEncoder.matches(password, encodedPassword);
    }
}
