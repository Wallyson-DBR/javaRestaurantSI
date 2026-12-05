package com.senai.restaurante.service;

import com.senai.restaurante.client.ViaCepClient;
import com.senai.restaurante.model.Cliente;
import com.senai.restaurante.model.Endereco;
import com.senai.restaurante.repository.ClienteReposiory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteReposiory repository;
    private final ViaCepClient viaCepClient;

    @Transactional
    public void salvar(Cliente cliente) {
        if (cliente.getEndereco() == null) {
            cliente.setEndereco(new Endereco());
        }

        String cepInformado = cliente.getEndereco().getCep();
        if (cepInformado != null && !cepInformado.isBlank()) {
            var dadosCep = viaCepClient.buscarCep(cepInformado);
            Endereco endereco = cliente.getEndereco();

            endereco.setCep(dadosCep.cep());
            endereco.setLogradouro(dadosCep.logradouro());
            endereco.setBairro(dadosCep.bairro());
            endereco.setCidade(dadosCep.localidade());
            endereco.setUf(dadosCep.uf());

            if (endereco.getComplemento() == null || endereco.getComplemento().isBlank()) {
                endereco.setComplemento(dadosCep.complemento());
            }
        }

        repository.save(cliente);
    }
}