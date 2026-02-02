package com.mario.pacientes.service;

import com.mario.pacientes.model.Pacientes;
import com.mario.pacientes.repository.PacientesRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacientesService {

    private final PacientesRepository pacientesRepository;

    public Pacientes guardar (Pacientes pacientes){
        return pacientesRepository.save(pacientes);
    }

    public void eliminar(Integer id){
        pacientesRepository.deleteById(id);
    }

    public Pacientes buscarporId(Integer id){
        return pacientesRepository.findById(id).orElse(null);
    }

    public List<Pacientes> listarTodos(){
        return pacientesRepository.findAll();
    }

    public PacientesService(PacientesRepository pacientesRepository){
        this.pacientesRepository=pacientesRepository;
    }
}
