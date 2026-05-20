package com.example.AtividadePontuada02.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class FornecedorRequestDTO {

    @NotBlank(message = "Informe o nome do fornecedor.")
    private String nome;

    @NotBlank(message = "Informe o CNPJ do fornecedor.")
    private String cnpj;

    @NotBlank(message = "Informe o email do fornecedor.")
    @Email(message = "Informe um email válido.")
    private String email;

    @NotBlank(message = "Informe o telefone do fornecedor.")
    private String telefone;

    public FornecedorRequestDTO() {
    }

    public FornecedorRequestDTO(
            String nome,
            String cnpj,
            String email,
            String telefone) {

        this.nome = nome;
        this.cnpj = cnpj;
        this.email = email;
        this.telefone = telefone;
    }

    public @NotBlank(message = "Informe o nome do fornecedor.")
    String getNome() {

        return nome;
    }

    public void setNome(
            @NotBlank(message = "Informe o nome do fornecedor.")
            String nome) {

        this.nome = nome;
    }

    public @NotBlank(message = "Informe o CNPJ do fornecedor.")
    String getCnpj() {

        return cnpj;
    }

    public void setCnpj(
            @NotBlank(message = "Informe o CNPJ do fornecedor.")
            String cnpj) {

        this.cnpj = cnpj;
    }

    public @NotBlank(message = "Informe o email do fornecedor.")
    @Email(message = "Informe um email válido.")
    String getEmail() {

        return email;
    }

    public void setEmail(
            @NotBlank(message = "Informe o email do fornecedor.")
            @Email(message = "Informe um email válido.")
            String email) {

        this.email = email;
    }

    public @NotBlank(message = "Informe o telefone do fornecedor.")
    String getTelefone() {

        return telefone;
    }

    public void setTelefone(
            @NotBlank(message = "Informe o telefone do fornecedor.")
            String telefone) {

        this.telefone = telefone;
    }
}