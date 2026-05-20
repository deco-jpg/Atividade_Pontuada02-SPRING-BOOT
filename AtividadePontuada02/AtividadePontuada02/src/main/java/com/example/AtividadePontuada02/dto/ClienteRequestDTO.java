package com.example.AtividadePontuada02.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClienteRequestDTO {

    @NotBlank(message = "Informe o nome do cliente.")
    private String nome;

    @NotBlank(message = "Informe o CPF do cliente.")
    private String cpf;

    @NotBlank(message = "Informe a data de nascimento.")
    private String dataNascimento;

    @NotBlank(message = "Informe o email do cliente.")
    @Email(message = "Informe um email válido.")
    private String email;

    @NotBlank(message = "Informe a senha.")
    @Size(min = 6, max = 18,
            message = "A senha deve conter entre 6 e 18 caracteres.")
    private String senha;

    public ClienteRequestDTO() {
    }

    public ClienteRequestDTO(String nome,
                             String cpf,
                             String dataNascimento,
                             String email,
                             String senha) {

        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.senha = senha;
    }

    public @NotBlank(message = "Informe o nome do cliente.")
    String getNome() {

        return nome;
    }

    public void setNome(
            @NotBlank(message = "Informe o nome do cliente.")
            String nome) {

        this.nome = nome;
    }

    public @NotBlank(message = "Informe o CPF do cliente.")
    String getCpf() {

        return cpf;
    }

    public void setCpf(
            @NotBlank(message = "Informe o CPF do cliente.")
            String cpf) {

        this.cpf = cpf;
    }

    public @NotBlank(message = "Informe a data de nascimento.")
    String getDataNascimento() {

        return dataNascimento;
    }

    public void setDataNascimento(
            @NotBlank(message = "Informe a data de nascimento.")
            String dataNascimento) {

        this.dataNascimento = dataNascimento;
    }

    public @NotBlank(message = "Informe o email do cliente.")
    @Email(message = "Informe um email válido.")
    String getEmail() {

        return email;
    }

    public void setEmail(
            @NotBlank(message = "Informe o email do cliente.")
            @Email(message = "Informe um email válido.")
            String email) {

        this.email = email;
    }

    public @NotBlank(message = "Informe a senha.")
    @Size(min = 6, max = 18,
            message = "A senha deve conter entre 6 e 18 caracteres.")
    String getSenha() {

        return senha;
    }

    public void setSenha(
            @NotBlank(message = "Informe a senha.")
            @Size(min = 6, max = 18,
                    message = "A senha deve conter entre 6 e 18 caracteres.")
            String senha) {

        this.senha = senha;
    }
}