package cl.duoc.Eventix.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.Eventix.dto.request.EventoCreateRequest;
import cl.duoc.Eventix.dto.request.EventoUpdateRequest;
import cl.duoc.Eventix.dto.response.EventoResponse;
import cl.duoc.Eventix.service.EventoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/Eventix")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // ENDPOINT CREAR EVENTO
    @PostMapping
    public ResponseEntity<?> guardarEvento(@Valid @RequestBody EventoCreateRequest request) {
        EventoResponse eventoGuardado = eventoService.crearEvento(request);

        if (eventoGuardado == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(eventoGuardado);
        }
    }

    // ENDPOINT LISTAR TODOS
    @GetMapping
    public ResponseEntity<?> obtenerTodo() {
        List<EventoResponse> eventoResponse = eventoService.obtenerTodoEvento();
        if (eventoResponse == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(eventoResponse);
        }
    }

    // ENDPOINT Buscar por ID
    @GetMapping("/{idEvento}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer idEvento) {
        EventoResponse eventoResponse = eventoService.buscarPorId(idEvento);
        if (eventoResponse == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(eventoResponse);
        }
    }

    // ENDPOINT ACTUALIZAR POR ID
    @PutMapping("/{idEvento}")
    public ResponseEntity<?> actualizarEvento(
            @PathVariable Integer idEvento,
            @Valid @RequestBody EventoUpdateRequest request) {

        EventoResponse eventoActualizado = eventoService.actualizarEvento(idEvento, request);
        if (eventoActualizado == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(eventoActualizado);
        }
    }

    // Eliminar Evento
    public ResponseEntity<Void> eliminarEvento(@PathVariable Integer idEvento) {
        boolean eliminado = eventoService.eliminarEvento(idEvento);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    // Ordenar Eventos Por Tipo
    @GetMapping("/{tipoEvento}")
    public ResponseEntity<?> ordenarPorTipo() {
        List<EventoResponse> eventoResponse = eventoService.OrdenarEventos();
        if (eventoResponse == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(eventoResponse);
        }
    }
}
