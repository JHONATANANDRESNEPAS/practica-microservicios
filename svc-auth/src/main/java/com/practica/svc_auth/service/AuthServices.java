package com.practica.svc_auth.service;

import com.practica.svc_auth.dto.CredentialsRequest;
import com.practica.svc_auth.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthServices {

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    public Map<String, String> login(CredentialsRequest dto) {
        return authRepository.findByUsername(dto.getUsername())
                .filter(c -> bCryptPasswordEncoder.matches(dto.getPassword(), c.getPassword()))
                .map(c -> Map.of(
                        "token", "" + System.currentTimeMillis(),
                        "mensaje", "Login exitoso"))
                .orElse(Map.of("error", "Credenciales invalidas"));
    }
}