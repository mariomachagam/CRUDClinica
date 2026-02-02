package com.mario.pacientes.controller;

import com.mario.pacientes.model.Pacientes;
import com.mario.pacientes.model.Procedimientos;
import com.mario.pacientes.repository.PacientesRepository;
import com.mario.pacientes.repository.ProcedimientosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/procedimientos")
public class ProcedimientosController {

    private final ProcedimientosRepository repo;
    private final PacientesRepository pacientesRepository;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("lista", repo.findAll());
        return "procedimientos/listar";
    }

    @GetMapping("/nueva")
    public String nuevoProcedimiento(Model model){
        model.addAttribute("procedimiento", new Procedimientos());
        model.addAttribute("pacientes", pacientesRepository.findAll());
        return "procedimientos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Procedimientos procedimiento,
                          @RequestParam Integer idpaciente){

        Pacientes paciente = pacientesRepository.findById(idpaciente)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        procedimiento.setPacientes(paciente);

        repo.save(procedimiento);
        return "redirect:/procedimientos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        model.addAttribute("procedimiento", repo.findById(id).orElse(null));
        model.addAttribute("pacientes", pacientesRepository.findAll());
        return "procedimientos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/procedimientos";
    }
}