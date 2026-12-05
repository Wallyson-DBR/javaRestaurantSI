package com.senai.restaurante.repository;
import com.senai.restaurante.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteReposiory extends JpaRepository<Cliente, Long> {

}
