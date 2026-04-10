package cl.duoc.Eventix.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.Eventix.dto.request.EventoCreateRequest;
import cl.duoc.Eventix.dto.request.EventoUpdateRequest;
import cl.duoc.Eventix.dto.response.EventoResponse;
import cl.duoc.Eventix.model.Evento;
import cl.duoc.Eventix.repository.EventoRepository;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    // CREAR EVENTO

    public EventoResponse crearEvento(EventoCreateRequest request) {
        Evento evento = new Evento();

        evento.setIdEvento(request.getIdEvento());
        evento.setNombreEvento(request.getNombreEvento());
        evento.setTipoEvento(request.getTipoEvento());
        evento.setFechaEvento(request.getFechaEvento());
        evento.setUbicacionEvento(request.getUbicacionEvento());
        evento.setCapacidadEvento(request.getCapacidadEvento());

        Optional buscarEvento = eventoRepository.buscarPorId(evento.getIdEvento());

        if (buscarEvento.isPresent()) {
            return null;
        }
        Evento eventoGuardado = eventoRepository.guardarEvento(evento);
        return new EventoResponse(
                evento.getIdEvento(),
                eventoGuardado.getNombreEvento(),
                eventoGuardado.getTipoEvento(),
                eventoGuardado.getFechaEvento(),
                eventoGuardado.getUbicacionEvento(),
                eventoGuardado.getCapacidadEvento());
    }

    // Listar TODO
    public List<EventoResponse> obtenerTodoEvento() {
        List<Evento> eventos = eventoRepository.obtenerTodoEvento();
        List<EventoResponse> response = new ArrayList<>();

        for (Evento evento : eventos) {
            EventoResponse respuesta = new EventoResponse(
                    evento.getIdEvento(),
                    evento.getNombreEvento(),
                    evento.getTipoEvento(),
                    evento.getFechaEvento(),
                    evento.getUbicacionEvento(),
                    evento.getCapacidadEvento());
            response.add(respuesta);
        }
        return response;
    }

    // Buscar por ID
    public EventoResponse buscarPorId(Integer idEvento) {
        Evento evento = eventoRepository.buscarPorId(idEvento).orElse(null);
        if (evento == null) {
            return null;
        }
        return new EventoResponse(
                evento.getIdEvento(),
                evento.getNombreEvento(),
                evento.getTipoEvento(),
                evento.getFechaEvento(),
                evento.getUbicacionEvento(),
                evento.getCapacidadEvento());
    }

    // Eliminar
    public boolean eliminarEvento(Integer idEvento) {
        return eventoRepository.eliminarEvento(idEvento);
    }

    // Actulizar Evento
    public EventoResponse actualizarEvento(Integer idEvento, EventoUpdateRequest request) {
        Evento evento = new Evento();

        evento.setIdEvento(idEvento);
        evento.setNombreEvento(request.getNombreEvento());
        evento.setTipoEvento(request.getTipoEvento());
        evento.setFechaEvento(request.getFechaEvento());
        evento.setUbicacionEvento(request.getUbicacionEvento());
        evento.setCapacidadEvento(request.getCapacidadEvento());

        Evento eventoActualizado = eventoRepository.actualizarEvento(evento);

        if (eventoActualizado == null) {
            return null;
        } else {
            return new EventoResponse(
                    evento.getIdEvento(),
                    evento.getNombreEvento(),
                    evento.getTipoEvento(),
                    evento.getFechaEvento(),
                    evento.getUbicacionEvento(),
                    evento.getCapacidadEvento());
        }
    }

    // Ordenar por Tipo de Evento
    public List<EventoResponse> OrdenarEventos() {
        List<Evento> eventos = eventoRepository.obtenerTodoEvento();
        eventos.sort(Comparator.comparing(Evento::getTipoEvento));
        List<EventoResponse> response = new ArrayList<>();

        for (Evento evento : eventos) {
            EventoResponse respuesta = new EventoResponse(
                    evento.getIdEvento(),
                    evento.getNombreEvento(),
                    evento.getTipoEvento(),
                    evento.getFechaEvento(),
                    evento.getUbicacionEvento(),
                    evento.getCapacidadEvento());
            response.add(respuesta);
        }
        return response;
    }

}
