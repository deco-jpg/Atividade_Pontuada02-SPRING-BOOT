package com.example.AtividadePontuada02.controller;

import com.example.AtividadePontuada02.dto.ClienteRequestDTO;
import com.example.AtividadePontuada02.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> salvar(@Valid @RequestBody ClienteRequestDTO dto) {

        service.salvar(dto);

        return ResponseEntity.status(201)
                .body(Map.of("mensagem", "Cadastrado com sucesso."));
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id,
                                       @Valid @RequestBody ClienteRequestDTO dto) {

        service.atualizar(id, dto);

        return ResponseEntity.ok(Map.of("mensagem", "Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.ok(Map.of("mensagem", "Deletado com sucesso."));
    }
}