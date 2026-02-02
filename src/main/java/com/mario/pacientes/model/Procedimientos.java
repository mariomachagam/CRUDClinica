package com.mario.pacientes.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "procedimientos")
@Data
public class Procedimientos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idproc;

    @Column(nullable = false)
    private String nombreprocedimiento;

    @ManyToOne
    @JoinColumn(name = "idpaciente", nullable = false)
    private Pacientes pacientes;
}
