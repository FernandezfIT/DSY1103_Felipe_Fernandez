package cl.duoc.Eventix.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evento {
    private Integer idEvento;
    private String nombreEvento;
    private String tipoEvento;
    private LocalDate fechaEvento;
    private String ubicacionEvento;
    private Integer capacidadEvento;
}
