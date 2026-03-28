package com.makemytrip.makemytrip.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.makemytrip.makemytrip.models.Users;
import com.makemytrip.makemytrip.services.UserServices;
import com.makemytrip.makemytrip.services.AuthServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.makemytrip.makemytrip.dto.LoginRequest;  

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServices authServices;

    // @PostMapping("/login")
    // public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    //     return ResponseEntity.ok(authServices.login(request));
    // }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authServices.login(request));
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authServices.signup(request));
    }

}
