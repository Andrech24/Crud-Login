package com.gymstore.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gymstore.backend.model.Producto;
import com.gymstore.backend.repository.ProductoRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    private boolean sesionValida(HttpSession session) {
        return session.getAttribute("usuarioId") != null;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listar(HttpSession session) {
        if (!sesionValida(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(productoRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Producto> guardar(@RequestBody Producto producto, HttpSession session) {
        if (!sesionValida(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(productoRepository.save(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto, HttpSession session) {
        if (!sesionValida(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        producto.setId(id);
        return ResponseEntity.ok(productoRepository.save(producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id, HttpSession session) {
        if (!sesionValida(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
