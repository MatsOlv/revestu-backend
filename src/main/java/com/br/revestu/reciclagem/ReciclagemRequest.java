package com.br.revestu.reciclagem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ReciclagemRequest(@NotBlank
                                String tipoMaterial,
                                @NotNull
                                LocalDateTime data,
                                @NotBlank
                                String PontoColeta) {
}
