package com.levelup.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data // Genera getters, setters y toString automáticamente
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;

    @Column(unique = true) // Evita correos duplicados a nivel de BD
    private String email;

    private String password;
    private LocalDate fechaNacimiento;
}