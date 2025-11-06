package org.idat.proyectoBase.model;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Solicitud {
    private Long id; // ID único de la solicitud

    @NotBlank(message = "La descripción de la solicitud es obligatoria")
    private String descripcion;

    @NotBlank(message = "El estado de la solicitud es obligatorio (ej: 'Pendiente', 'En proceso', 'Cerrada')")
    private String estado;

    // Relación simplificada con Cliente (objeto anidado)
    @NotNull(message = "Debe incluir información del cliente")
    @Valid // Permite validar los campos internos de la clase Cliente también
    private Cliente cliente;

    // Relación simplificada con Técnico (solo el ID, para gestionar en memoria)
    @NotNull(message = "Debe asignar un ID de técnico válido")
    @Min(value = 1, message = "El ID del técnico debe ser un número positivo")
    private Long tecnicoId;

    // Constructor vacío (necesario para Spring/JSON deserialization)
    public Solicitud() {}

    // Constructor con parámetros
    public Solicitud(Long id, String descripcion, String estado, Cliente cliente, Long tecnicoId) {
        this.id = id;
        this.descripcion = descripcion;
        this.estado = estado;
        this.cliente = cliente;
        this.tecnicoId = tecnicoId;
    }

    // Getters y Setters (Encapsulamiento)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Long getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(Long tecnicoId) {
        this.tecnicoId = tecnicoId;
    }
}
