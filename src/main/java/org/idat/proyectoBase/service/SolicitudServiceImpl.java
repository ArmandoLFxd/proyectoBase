package org.idat.proyectoBase.service;
import org.idat.proyectoBase.exception.ResourceNotFoundException;
import org.idat.proyectoBase.model.Solicitud;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service // Marca la clase como un componente de servicio en Spring
public class SolicitudServiceImpl implements ISolicitudService {
    // Simulación de la base de datos en memoria
    private final List<Solicitud> solicitudes = new ArrayList<>();

    // Generador de IDs autoincrementables (simulación)
    private final AtomicLong counter = new AtomicLong();

    @Override
    public Solicitud registrar(Solicitud solicitud){
        // Asignar un ID simulado
        solicitud.setId(counter.incrementAndGet());
        solicitudes.add(solicitud);
        return solicitud;
    }

    @Override
    public List<Solicitud> listarTodos() {
        return solicitudes;
    }

    @Override
    public Optional<Solicitud> listarPorId(Long id) {
        return solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    @Override
    public Solicitud actualizar(Long id, Solicitud solicitudActualizada) {
        // Buscar el índice de la solicitud a actualizar
        int index = -1;
        for (int i = 0; i < solicitudes.size(); i++) {
            if (solicitudes.get(i).getId().equals(id)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            // Mantener el ID original y reemplazar
            solicitudActualizada.setId(id);
            solicitudes.set(index, solicitudActualizada);
            return solicitudActualizada;
        }

        //Lanzar ResourceNotFoundException para que el ControllerAdvice lo maneje como 404
        throw new ResourceNotFoundException("Solicitud no encontrada con ID: " + id);
    }

    @Override
    public void eliminar(Long id) {
        // La implementación con streams facilita la eliminación, lanza excepción si no se elimina
        if (!solicitudes.removeIf(s -> s.getId().equals(id))) {
            //Lanzar ResourceNotFoundException para que el ControllerAdvice lo maneje como 404
            throw new ResourceNotFoundException("Solicitud no encontrada con ID: " + id);
        }
    }
}
