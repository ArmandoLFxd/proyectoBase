package org.idat.proyectoBase.service;
import org.idat.proyectoBase.model.Solicitud;
import java.util.List;
import java.util.Optional;

public interface ISolicitudService {
    //Operaciones CRUD
    Solicitud registrar(Solicitud solicitud);
    List<Solicitud> listarTodos();
    Optional<Solicitud> listarPorId(Long id);
    Solicitud actualizar(Long id, Solicitud solicitud);
    void eliminar(Long id);
}
