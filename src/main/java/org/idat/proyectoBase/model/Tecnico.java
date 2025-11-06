package org.idat.proyectoBase.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.Hidden; // <-- 1. Importar la anotación

@Hidden // <-- 2. ANOTACIÓN CLAVE: Excluye esta clase de la generación de la documentación
public class Tecnico {
    @NotNull(message = "El ID del técnico es obligatorio")
    @Positive(message = "El ID debe ser un número positivo")
    private Long id;

    @NotBlank(message = "El nombre del técnico es obligatorio")
    private String nombre;

    @NotBlank(message = "La especialidad del técnico es obligatoria")
    private String especialidad;

    // Constructor vacío
    public Tecnico() {}

    // Constructor con parámetros
    public Tecnico(Long id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    // Getters y Setters (Encapsulamiento)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}