package cl.duoc.Eventix.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventoCreateRequest {

    @Positive(message = "ID OBLIGATORIA")
    private Integer idEvento;

    @NotBlank(message = "NOMBRE OBKIGATORIO")
    @Size(min = 3, max = 100, message = "CARACTERES MINIMOS 3 / MAXIMOS 100")
    private String nombreEvento;

    @NotBlank(message = "TIPO OBKIGATORIO")
    @Size(min = 3, max = 100, message = "CARACTERES MINIMOS 3 / MAXIMOS 100")
    private String tipoEvento;

    @FutureOrPresent
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate fechaEvento;

    @NotBlank(message = "TIPO OBKIGATORIO")
    @Size(min = 3, max = 100, message = "CARACTERES MINIMOS 3 / MAXIMOS 100")
    private String ubicacionEvento;

    @Positive(message = "ID OBLIGATORIA")
    private Integer capacidadEvento;
}
