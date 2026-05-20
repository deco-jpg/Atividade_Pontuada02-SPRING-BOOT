package com.example.AtividadePontuada02.service;

import com.example.AtividadePontuada02.dto.FornecedorRequestDTO;
import com.example.AtividadePontuada02.dto.FornecedorResponseDTO;
import com.example.AtividadePontuada02.exception.EmailDuplicadoException;
import com.example.AtividadePontuada02.exception.ResourceNotFoundException;
import com.example.AtividadePontuada02.model.Fornecedor;
import com.example.AtividadePontuada02.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FornecedorService {

    private final FornecedorRepository repository;

    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    public FornecedorResponseDTO salvar(
            FornecedorRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {

            throw new EmailDuplicadoException(
                    "Fornecedor já cadastrado."
            );
        }

        Fornecedor fornecedor = new Fornecedor();

        fornecedor.setNome(dto.getNome());
        fornecedor.setCnpj(dto.getCnpj());
        fornecedor.setEmail(dto.getEmail());
        fornecedor.setTelefone(dto.getTelefone());

        repository.save(fornecedor);

        return converterParaResponse(fornecedor);
    }

    public List<FornecedorResponseDTO> listar() {

        List<Fornecedor> fornecedores =
                repository.findAll();

        List<FornecedorResponseDTO> lista =
                new ArrayList<>();

        for (Fornecedor fornecedor : fornecedores) {

            lista.add(converterParaResponse(fornecedor));
        }

        return lista;
    }

    public FornecedorResponseDTO buscarPorId(Long id) {

        Fornecedor fornecedor = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fornecedor não encontrado."
                        ));

        return converterParaResponse(fornecedor);
    }

    public FornecedorResponseDTO atualizar(
            Long id,
            FornecedorRequestDTO dto) {

        Fornecedor fornecedor = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fornecedor não encontrado."
                        ));

        fornecedor.setNome(dto.getNome());
        fornecedor.setCnpj(dto.getCnpj());
        fornecedor.setEmail(dto.getEmail());
        fornecedor.setTelefone(dto.getTelefone());

        repository.save(fornecedor);

        return converterParaResponse(fornecedor);
    }

    public void deletar(Long id) {

        Fornecedor fornecedor = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fornecedor não encontrado."
                        ));

        repository.delete(fornecedor);
    }

    private FornecedorResponseDTO converterParaResponse(
            Fornecedor fornecedor) {

        FornecedorResponseDTO response =
                new FornecedorResponseDTO();

        response.setNome(fornecedor.getNome());
        response.setEmail(fornecedor.getEmail());
        response.setTelefone(fornecedor.getTelefone());

        return response;
    }
}