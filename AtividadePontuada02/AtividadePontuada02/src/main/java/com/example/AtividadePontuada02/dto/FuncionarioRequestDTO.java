package com.example.AtividadePontuada02.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class FuncionarioRequestDTO {

    @NotBlank(message = "Informe o nome do funcionário.")
    private String nome;

    @NotBlank(message = "Informe o CPF do funcionário.")
    private String cpf;

    @NotBlank(message = "Informe o email do funcionário.")
    @Email(message = "Informe um email válido.")
    private String email;

    @NotBlank(message = "Informe o telefone do funcionário.")
    private String telefone;

    @NotBlank(message = "Informe o setor do funcionário.")
    private String setor;

    @Positive(message = "O salário deve ser maior que zero.")
    private double salario;

    public FuncionarioRequestDTO() {
    }

    public FuncionarioRequestDTO(String nome,
                                 String cpf,
                                 String email,
                                 String telefone,
                                 String setor,
                                 double salario) {

        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.setor = setor;
        this.salario = salario;
    }

    public @NotBlank(message = "Informe o nome do funcionário.")
    String getNome() {
        return nome;
    }

    public void setNome(
            @NotBlank(message = "Informe o nome do funcionário.")
            String nome) {

        this.nome = nome;
    }

    public @NotBlank(message = "Informe o CPF do funcionário.")
    String getCpf() {

        return cpf;
    }

    public void setCpf(
            @NotBlank(message = "Informe o CPF do funcionário.")
            String cpf) {

        this.cpf = cpf;
    }

    public @NotBlank(message = "Informe o email do funcionário.")
    @Email(message = "Informe um email válido.")
    String getEmail() {

        return email;
    }

    public void setEmail(
            @NotBlank(message = "Informe o email do funcionário.")
            @Email(message = "Informe um email válido.")
            String email) {

        this.email = email;
    }

    public @NotBlank(message = "Informe o telefone do funcionário.")
    String getTelefone() {

        return telefone;
    }

    public void setTelefone(
            @NotBlank(message = "Informe o telefone do funcionário.")
            String telefone) {

        this.telefone = telefone;
    }

    public @NotBlank(message = "Informe o setor do funcionário.")
    String getSetor() {

        return setor;
    }

    public void setSetor(
            @NotBlank(message = "Informe o setor do funcionário.")
            String setor) {

        this.setor = setor;
    }

    public @Positive(message = "O salário deve ser maior que zero.")
    double getSalario() {

        return salario;
    }

    public void setSalario(
            @Positive(message = "O salário deve ser maior que zero.")
            double salario) {

        this.salario = salario;
    }
}