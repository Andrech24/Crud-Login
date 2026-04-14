package com.gymstore.backend.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gymstore.backend.model.Usuario;
import com.gymstore.backend.repository.UsuarioRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Usuario usuario, HttpSession session) {
        Optional<Usuario> user = usuarioRepository.findByCorreoAndPassword(
                usuario.getCorreo(),
                usuario.getPassword());

        Map<String, Object> response = new HashMap<>();

        if (user.isPresent()) {
            session.setAttribute("usuarioId", user.get().getId());
            session.setAttribute("correo", user.get().getCorreo());

            response.put("mensaje", "Login correcto");
            response.put("correo", user.get().getCorreo());
            return ResponseEntity.ok(response);
        }

        response.put("mensaje", "Correo o contraseña incorrectos");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Usuario usuario) {
        Map<String, Object> response = new HashMap<>();

        if (usuario.getCorreo() == null || usuario.getCorreo().trim().isEmpty()
                || usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
            response.put("mensaje", "Debe ingresar correo y contraseña");
            return ResponseEntity.badRequest().body(response);
        }

        if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
            response.put("mensaje", "El correo ya está registrado");
            return ResponseEntity.badRequest().body(response);
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setCorreo(usuario.getCorreo().trim());
        nuevoUsuario.setPassword(usuario.getPassword().trim());
        usuarioRepository.save(nuevoUsuario);

        response.put("mensaje", "Usuario creado correctamente");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/verificar")
    public ResponseEntity<Map<String, Object>> verificarSesion(HttpSession session) {
        Map<String, Object> response = new HashMap<>();

        if (session.getAttribute("usuarioId") == null) {
            response.put("autenticado", false);
            response.put("mensaje", "No ha iniciado sesión");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        response.put("autenticado", true);
        response.put("correo", session.getAttribute("correo"));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpSession session) {
        session.invalidate();

        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Sesión cerrada correctamente");
        return ResponseEntity.ok(response);
    }
}
