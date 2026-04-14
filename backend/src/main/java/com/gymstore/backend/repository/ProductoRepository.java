package com.gymstore.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymstore.backend.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}