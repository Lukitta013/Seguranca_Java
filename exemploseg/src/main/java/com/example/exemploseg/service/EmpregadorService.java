package com.example.exemploseg.service;

import com.example.exemploseg.dto.EmpregadorRequestDTO;
import com.example.exemploseg.dto.EmpregadorResponseDTO;
import com.example.exemploseg.model.EmpregadorModel;
import com.example.exemploseg.repository.EmpregadorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpregadorService {
    private final EmpregadorRepository empregadorRepository;
    private final PasswordEncoder passwordEncoder;

    // -> Regras de negócio.

    public EmpregadorService(EmpregadorRepository empregadorRepository, PasswordEncoder passwordEncoder) {
        this.empregadorRepository = empregadorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public EmpregadorResponseDTO criar(EmpregadorRequestDTO dto){
        EmpregadorModel empregador = new EmpregadorModel();
        empregador.setNome(dto.getNome());
        empregador.setSobrenome(dto.getSobrenome());
        empregador.setCpf(dto.getCpf());

        empregador.setSenha(passwordEncoder.encode(dto.getSenha()));

        empregador.setRole("ROLE_EMPREGADOR");

        EmpregadorModel salvo = empregadorRepository.save(empregador);
        return new EmpregadorResponseDTO(salvo);
    }

    public List<EmpregadorResponseDTO> findAll() {

        return empregadorRepository.findAll()
                .stream()
                .map(EmpregadorResponseDTO::new)
                .toList();
        //Objeto entra -> passa pelo map -> sai transformado -> e vira lista.
    }

}
