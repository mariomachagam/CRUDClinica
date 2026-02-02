package com.mario.pacientes.repository;

import com.mario.pacientes.model.Pacientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

    public interface PacientesRepository extends JpaRepository<Pacientes,Integer>{

    }

