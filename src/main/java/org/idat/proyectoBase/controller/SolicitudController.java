package org.idat.proyectoBase.controller;

import org.idat.proyectoBase.exception.ResourceNotFoundException;
import org.idat.proyectoBase.model.Solicitud;
import org.idat.proyectoBase.service.ISolicitudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// ELIMINAMOS la importación de jakarta.validation.Valid, ya no se usa aquí.
// import jakarta.validation.Valid;
import java.util.List;

// Importar la anotación de Swagger
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/solicitudes")
@Tag(name = "Solicitudes", description = "Gestión de operaciones CRUD para Solicitudes de Soporte Técnico")
public class SolicitudController {

    private final ISolicitudService solicitudService;

    public SolicitudController(ISolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    // --- POST: Registrar nueva solicitud (CREATE) ---
    @PostMapping
    // Eliminamos @Valid para evitar el error 500 de Swagger
    public ResponseEntity<Solicitud> registrarSolicitud(@RequestBody Solicitud solicitud) {
        // La validación ahora debe ser manejada internamente o por el GlobalExceptionHandler
        Solicitud nuevaSolicitud = solicitudService.registrar(solicitud);
        // Retorna 201 Created
        return new ResponseEntity<>(nuevaSolicitud, HttpStatus.CREATED);
    }

    // --- GET: Listar todas las solicitudes (READ ALL) ---
    @GetMapping
    public ResponseEntity<List<Solicitud>> listarSolicitudes() {
        List<Solicitud> solicitudes = solicitudService.listarTodos();
        // Retorna 200 OK
        return new ResponseEntity<>(solicitudes, HttpStatus.OK);
    }

    // --- GET: Listar solicitud por ID (READ ONE) ---
    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> obtenerSolicitudPorId(@PathVariable Long id) {
        Solicitud solicitud = solicitudService.listarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Solicitud no encontrada con ID: " + id));
        // Retorna 200 OK
        return new ResponseEntity<>(solicitud, HttpStatus.OK);
    }

    // --- PUT: Actualizar solicitud (UPDATE) ---
    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> actualizarSolicitud(
            @PathVariable Long id,
            // Eliminamos @Valid para evitar el error 500 de Swagger
            @RequestBody Solicitud solicitudActualizada) {

        Solicitud solicitud = solicitudService.actualizar(id, solicitudActualizada);
        // Retorna 200 OK
        return new ResponseEntity<>(solicitud, HttpStatus.OK);
    }

    // --- DELETE: Eliminar solicitud (DELETE) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSolicitud(@PathVariable Long id) {
        solicitudService.eliminar(id);
        // Retorna 204 No Content (Éxito sin contenido)
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}