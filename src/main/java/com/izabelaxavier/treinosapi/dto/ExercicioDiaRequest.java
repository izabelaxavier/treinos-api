
package com.izabelaxavier.treinosapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ExercicioDiaRequest {

    @NotNull(message = "O ID do exercício é obrigatório")
    private Long exercicioId;

    @NotBlank(message = "O dia da semana é obrigatório")
    private String diaSemana;

    public Long getExercicioId() {
        return exercicioId;
    }

    public void setExercicioId(Long exercicioId) {
        this.exercicioId = exercicioId;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }
}
