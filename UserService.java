package org.example.decisionengine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private Map<String, String> users = new HashMap<>();
    private Map<String, String> roles = new HashMap<>();

    @Autowired
    private PasswordEncoder encoder;

    public UserService(PasswordEncoder encoder) {
        this.encoder = encoder;

        users.put("user", encoder.encode("1234"));
        roles.put("user", "USER");

        users.put("admin", encoder.encode("admin"));
        roles.put("admin", "ADMIN");
    }

    public boolean validate(String username, String password) {
        if (!users.containsKey(username)) return false;
        return encoder.matches(password, users.get(username));
    }

    public String getRole(String username) {
        return roles.get(username);
    }
}
