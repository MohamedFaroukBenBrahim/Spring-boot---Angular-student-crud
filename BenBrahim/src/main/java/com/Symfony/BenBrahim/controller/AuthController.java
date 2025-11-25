package com.Symfony.BenBrahim.controller;

import com.Symfony.BenBrahim.entity.AppUser;
import com.Symfony.BenBrahim.repository.AppUserRepository;
import com.Symfony.BenBrahim.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder encoder;
    @Autowired private AppUserRepository repo;
    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AppUser user) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        AppUser appUser = repo.findByUsername(user.getUsername()).get();
        String token = jwtUtil.generateToken(appUser.getUsername(), appUser.getRole());
        return Map.of("token", token);
    }


}