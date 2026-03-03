package com.aprendendoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aprendendoValidation.Entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {

}
