package com.example.exemploseg.repository;

import com.example.exemploseg.dto.EmpregadorRequestDTO;
import com.example.exemploseg.dto.EmpregadorResponseDTO;
import com.example.exemploseg.model.EmpregadorModel;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmpregadorRepository extends JpaRepository<EmpregadorModel, Long> {
    Optional<EmpregadorModel> findById(Long id);

}
