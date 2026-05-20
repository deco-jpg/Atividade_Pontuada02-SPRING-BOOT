package com.example.AtividadePontuada02.service;

import com.example.AtividadePontuada02.dto.FuncionarioRequestDTO;
import com.example.AtividadePontuada02.dto.FuncionarioResponseDTO;
import com.example.AtividadePontuada02.exception.EmailDuplicadoException;
import com.example.AtividadePontuada02.exception.ResourceNotFoundException;
import com.example.AtividadePontuada02.model.Funcionario;
import com.example.AtividadePontuada02.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public FuncionarioResponseDTO salvar(
            FuncionarioRequestDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {

            throw new EmailDuplicadoException(
                    "Funcionário já cadastrado."
            );
        }

        Funcionario funcionario = new Funcionario();

        funcionario.setNome(dto.getNome());
        funcionario.setCpf(dto.getCpf());
        funcionario.setEmail(dto.getEmail());
        funcionario.setTelefone(dto.getTelefone());
        funcionario.setSetor(dto.getSetor());
        funcionario.setSalario(dto.getSalario());

        repository.save(funcionario);

        return converterParaResponse(funcionario);
    }

    public List<FuncionarioResponseDTO> listar() {

        List<Funcionario> funcionarios =
                repository.findAll();

        List<FuncionarioResponseDTO> lista =
                new ArrayList<>();

        for (Funcionario funcionario : funcionarios) {

            lista.add(converterParaResponse(funcionario));
        }

        return lista;
    }

    public FuncionarioResponseDTO buscarPorId(Long id) {

        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Funcionário não encontrado."
                        ));

        return converterParaResponse(funcionario);
    }

    public FuncionarioResponseDTO atualizar(
            Long id,
            FuncionarioRequestDTO dto) {

        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Funcionário não encontrado."
                        ));

        funcionario.setNome(dto.getNome());
        funcionario.setCpf(dto.getCpf());
        funcionario.setEmail(dto.getEmail());
        funcionario.setTelefone(dto.getTelefone());
        funcionario.setSetor(dto.getSetor());
        funcionario.setSalario(dto.getSalario());

        repository.save(funcionario);

        return converterParaResponse(funcionario);
    }

    public void deletar(Long id) {

        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Funcionário não encontrado."
                        ));

        repository.delete(funcionario);
    }

    private FuncionarioResponseDTO converterParaResponse(
            Funcionario funcionario) {

        FuncionarioResponseDTO response =
                new FuncionarioResponseDTO();

        response.setNome(funcionario.getNome());
        response.setEmail(funcionario.getEmail());
        response.setTelefone(funcionario.getTelefone());
        response.setSetor(funcionario.getSetor());
        response.setSalario(funcionario.getSalario());

        return response;
    }
}