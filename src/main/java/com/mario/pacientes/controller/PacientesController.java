package com.mario.pacientes.controller;

import com.mario.pacientes.model.Pacientes;
import com.mario.pacientes.repository.PacientesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/pacientes")
public class PacientesController {

    private final PacientesRepository repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", repo.findAll());
        return "pacientes/listar";
    }

    @GetMapping("/nueva")
    public String nuevoPaciente(Model model) {
        model.addAttribute("paciente", new Pacientes());
        return "pacientes/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pacientes paciente) {
        repo.save(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        model.addAttribute("paciente", repo.findById(id).orElse(new Pacientes()));
        return "pacientes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/pacientes";
    }
}