package com.example.AtividadePontuada02.service;

import com.example.AtividadePontuada02.dto.ClienteRequestDTO;
import com.example.AtividadePontuada02.dto.ClienteResponseDTO;
import com.example.AtividadePontuada02.exception.EmailDuplicadoException;
import com.example.AtividadePontuada02.exception.ResourceNotFoundException;
import com.example.AtividadePontuada02.model.Cliente;
import com.example.AtividadePontuada02.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteResponseDTO salvar(
            ClienteRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {

            throw new EmailDuplicadoException(
                    "Cliente já cadastrado."
            );
        }

        Cliente cliente = new Cliente();

        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setDataNascimento(dto.getDataNascimento());
        cliente.setEmail(dto.getEmail());
        cliente.setSenha(dto.getSenha());

        repository.save(cliente);

        return converterParaResponse(cliente);
    }

    public List<ClienteResponseDTO> listar() {

        List<Cliente> clientes = repository.findAll();

        List<ClienteResponseDTO> lista = new ArrayList<>();

        for (Cliente cliente : clientes) {

            lista.add(converterParaResponse(cliente));
        }

        return lista;
    }

    public ClienteResponseDTO buscarPorId(Long id) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente não encontrado."
                        ));

        return converterParaResponse(cliente);
    }

    public ClienteResponseDTO atualizar(
            Long id,
            ClienteRequestDTO dto) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente não encontrado."
                        ));

        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setDataNascimento(dto.getDataNascimento());
        cliente.setEmail(dto.getEmail());
        cliente.setSenha(dto.getSenha());

        repository.save(cliente);

        return converterParaResponse(cliente);
    }

    public void deletar(Long id) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente não encontrado."
                        ));

        repository.delete(cliente);
    }

    private ClienteResponseDTO converterParaResponse(
            Cliente cliente) {

        ClienteResponseDTO response =
                new ClienteResponseDTO();

        response.setNome(cliente.getNome());
        response.setDataNascimento(
                cliente.getDataNascimento());

        response.setEmail(cliente.getEmail());

        return response;
    }
}