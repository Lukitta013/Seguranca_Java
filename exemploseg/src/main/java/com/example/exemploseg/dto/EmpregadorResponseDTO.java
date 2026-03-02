package com.example.exemploseg.dto;

import com.example.exemploseg.model.EmpregadorModel;

public class EmpregadorResponseDTO {
    private Long id;
    private String nome;
    private String sobrenome;
    private String cpf;
    private String role;

    public EmpregadorResponseDTO(EmpregadorModel empregadorModel) {
        this.id = empregadorModel.getId();
        this.nome = empregadorModel.getNome();
        this.sobrenome = empregadorModel.getSobrenome();
        this.cpf = empregadorModel.getCpf();
        this.role = empregadorModel.getRole();

    }
}
