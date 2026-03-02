package com.example.exemploseg.controller;

import com.example.exemploseg.dto.EmpregadorRequestDTO;
import com.example.exemploseg.dto.EmpregadorResponseDTO;
import com.example.exemploseg.repository.EmpregadorRepository;
import com.example.exemploseg.service.EmpregadorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empregador")
public class EmpregadorController {
    private EmpregadorService empregadorService;

    //Controller -> Não ter lógica de negócio.

    public EmpregadorController(EmpregadorService empregadorService) {
        this.empregadorService = empregadorService;
    }

    @PostMapping
    public ResponseEntity<EmpregadorResponseDTO> criar(@RequestBody @Valid EmpregadorRequestDTO dto) {
        return ResponseEntity.ok(empregadorService.criar(dto));
    }

    @GetMapping
    @PreAuthorize(("hasRole('ADMIN')"))
    public ResponseEntity<List<EmpregadorResponseDTO>> listar() {
        return ResponseEntity.ok(empregadorService.findAll());
    }
}
