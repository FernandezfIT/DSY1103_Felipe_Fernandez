package cl.duoc.Eventix.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import cl.duoc.Eventix.model.Evento;

@Repository
public class EventoRepository {

    // LISTA EVENTOS
    private final List<Evento> listaEventos = new ArrayList<>();

    // Guardar EVENTO
    public Evento guardarEvento(Evento evento){
        listaEventos.add(evento);
        return evento;
    }

    // LISTAR TODOS
    public List<Evento> obtenerTodoEvento(){
        return new ArrayList<>(listaEventos);
    }

    // BUSCAR POR ID
    public Optional<Evento> buscarPorId(Integer idEvento){
        for (Evento evento : listaEventos) {
            if (idEvento.equals(evento.getIdEvento())) {
                return Optional.of(evento);
            }
        }
        return Optional.empty();
    }

    // ACTUALIZAR EVENTO
    public Evento actualizarEvento(Evento actualizar){
        for (Evento evento : listaEventos) {
            if (evento.getIdEvento().equals(actualizar.getIdEvento())) {
                evento.setIdEvento(actualizar.getIdEvento());
                evento.setNombreEvento(actualizar.getNombreEvento());
                evento.setTipoEvento(actualizar.getTipoEvento());
                evento.setFechaEvento(actualizar.getFechaEvento());
                evento.setUbicacionEvento(actualizar.getUbicacionEvento());
                evento.setCapacidadEvento(actualizar.getCapacidadEvento());

                return evento;
            }
        }

        return null;
    }

    // Eliminar Evento
    public boolean eliminarEvento(Integer idEvento){
        for (Evento evento : listaEventos) {
            if (idEvento.equals(evento.getIdEvento())) {
                listaEventos.remove(evento);
                return true;
            }
        }
        return false;
    }
}
