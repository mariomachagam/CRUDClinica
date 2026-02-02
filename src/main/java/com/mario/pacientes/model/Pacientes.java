
//todos los campos de la tabla
package com.mario.pacientes.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="pacientes")
@NoArgsConstructor

//Añadimos los getter, setter y el constructor con los argumentos (*)
@Getter
@Setter
@AllArgsConstructor

//El data corresponde a los tres anteriores (*)
@Data

public class Pacientes {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int idpaciente;

    //Campo unico
    @Column(unique=true,nullable = false)
    private int num_historial;

    //para poner que un campo no pueda ser nulo(*)
    @Column(nullable = false)
    private String nombre;

    private String apellidos;

    //para poner que un campo sea unico (*)
    @Column (unique = true)
    private String dni;

    @Enumerated(EnumType.STRING)
    private Tratamiento tratamiento;




}
