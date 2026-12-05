package com.senai.restaurante.controller;

import com.senai.restaurante.enums.CategoriaEnum;
import com.senai.restaurante.model.Prato;
import com.senai.restaurante.repository.PratosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/pratos")
@RequiredArgsConstructor
public class PratoController {

    private final PratosRepository repository;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("pratos", repository.findAll());
        return "pratos/list";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(Model model) {
        model.addAttribute("prato", new Prato());
        model.addAttribute("categorias", CategoriaEnum.values());
        return "pratos/forms";
    }

    @PostMapping("/salvar")
    public String salvar(Prato prato) {
        repository.save(prato);
        return "redirect:/pratos/listar";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable("id") Long id) {
        repository.deleteById(id);
        return "redirect:/pratos/listar";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable("id") Long id, Model model) {
        Prato prato = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Prato inválido: " + id));
        model.addAttribute("prato", prato);
        model.addAttribute("categorias", CategoriaEnum.values());
        return "pratos/forms";
    }
}
