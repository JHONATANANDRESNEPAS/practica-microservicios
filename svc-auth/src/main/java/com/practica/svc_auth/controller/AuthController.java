package com.practica.svc_auth.controller;

import com.practica.svc_auth.dto.CredentialsRequest;
import com.practica.svc_auth.service.AuthServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthServices authServices;

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody CredentialsRequest dto) {
        return authServices.login(dto);
    }
}