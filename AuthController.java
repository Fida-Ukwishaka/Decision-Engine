package org.example.decisionengine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest req) {

        if (!userService.validate(req.username, req.password)) {
            throw new RuntimeException("Invalid credentials");
        }
        String role = userService.getRole(req.username);
        String token = JwtUtil.generateToken(req.username, role);

        Map<String, String> response = new HashMap<>();
        response.put("token", token);

        return response;
    }
}
