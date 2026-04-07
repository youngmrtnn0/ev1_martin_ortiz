package com.example.Evaluaciondv1_MartinOrtiz.model;

import jakarta.validation.contains.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Tarea {

    private Long id;

    private String nombre;
    @NotBlank(message = "El nombre es obligatorio")
    
    @NotBlank(message = "el email es obligatorio")
    @email(message = "formato inaudido")
    private String email;

    @NotBlank (message = "El telefono es obligatorio")
    private String telefono;



    private boolean activo;
    
}
