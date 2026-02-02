package com.mario.pacientes.repository;

import com.mario.pacientes.model.Procedimientos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcedimientosRepository extends JpaRepository<Procedimientos, Integer> {

}
