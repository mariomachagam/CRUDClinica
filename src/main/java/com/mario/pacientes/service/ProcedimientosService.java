package com.mario.pacientes.service;

import com.mario.pacientes.model.Procedimientos;
import com.mario.pacientes.repository.ProcedimientosRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProcedimientosService {

    private final ProcedimientosRepository procedimientosRepository;

    public ProcedimientosService(ProcedimientosRepository procedimientosRepository){
        this.procedimientosRepository = procedimientosRepository;
    }

    public Procedimientos guardar(Procedimientos procedimientos){
        return procedimientosRepository.save(procedimientos);
    }

    public void eliminar(Integer id){
        procedimientosRepository.deleteById(id);
    }

    public Procedimientos buscarporId(Integer id){
        return procedimientosRepository.findById(id).orElse(null);
    }

    public List<Procedimientos> listarTodos(){
        return procedimientosRepository.findAll();
    }
}
