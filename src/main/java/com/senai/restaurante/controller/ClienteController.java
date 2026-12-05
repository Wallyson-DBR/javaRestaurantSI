package com.senai.restaurante.controller;

import com.senai.restaurante.model.Cliente;
import com.senai.restaurante.repository.ClienteReposiory;
import com.senai.restaurante.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteReposiory repository;
    private final ClienteService clienteService;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("clientes", repository.findAll());
        return "clientes/list";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/forms";
    }

    @PostMapping("/salvar")
    public String salvar(Cliente cliente, Model model) {
        try {
            clienteService.salvar(cliente);
            return "redirect:/clientes/listar";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("erroCep", "Já existe um cliente cadastrado com este e-mail.");
            return "clientes/forms";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("erroCep", ex.getMessage());
            return "clientes/forms";
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable("id") Long id) {
        repository.deleteById(id);
        return "redirect:/clientes/listar";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable("id") Long id, Model model) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente inválido: " + id));
        model.addAttribute("cliente", cliente);
        return "clientes/forms";
    }
}