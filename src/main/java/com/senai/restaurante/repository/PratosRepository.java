package com.senai.restaurante.repository;
import com.senai.restaurante.model.Prato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PratosRepository extends JpaRepository<Prato, Long> {



}