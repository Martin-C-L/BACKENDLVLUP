package com.levelup.backend.controller;

import com.levelup.backend.entity.Usuario;
import com.levelup.backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/registro")
    public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return ResponseEntity.badRequest().body("Error: El correo ya está registrado.");
        }
        usuarioRepository.save(usuario);
        return ResponseEntity.ok(Map.of("mensaje", "Registro exitoso"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUsuario(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email"); // Ojo: en tu React usas 'email', no 'usuario'
        String password = credenciales.get("password");

        return usuarioRepository.findByEmailAndPassword(email, password)
                .map(usuario -> ResponseEntity.ok(usuario))
                .orElse(ResponseEntity.status(401).build());
    }
}