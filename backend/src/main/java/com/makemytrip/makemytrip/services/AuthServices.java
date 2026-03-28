package com.makemytrip.makemytrip.services;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.makemytrip.makemytrip.models.Users;
import com.makemytrip.makemytrip.repositories.UserRepository;
import com.makemytrip.makemytrip.utils.JwtUtil;
import java.util.Optional;
import com.makemytrip.makemytrip.dto.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.makemytrip.makemytrip.dto.LoginResponse;
import com.makemytrip.makemytrip.dto.LoginRequest;

@Service
@RequiredArgsConstructor
public class AuthServices {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // 🔐 LOGIN
    public String login(LoginRequest request) {
        // ✅ Optional is used only for return values (usually from repository methods).
        Optional<Users> optionalUser = userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        Users user = optionalUser.get();

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!passwordMatches) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateJwtToken(user.getEmail(), user.getRole());

        return new LoginResponse(token).getToken();
    }

    // 📝 SIGNUP
    public String signup(LoginRequest request) {

        Optional<Users> existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Email is already registered");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        Users user = new Users();
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);

        if (user.getRole() == null) {
            user.setRole("USER");
        }

        userRepository.save(user);

        return "Signup successful";
    }

}
