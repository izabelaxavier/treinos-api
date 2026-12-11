
package com.izabelaxavier.treinosapi.controller;

import com.izabelaxavier.treinosapi.dto.ExercicioDiaRequest;
import com.izabelaxavier.treinosapi.model.ExercicioDia;
import com.izabelaxavier.treinosapi.service.ExercicioDiaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exercicios-dia")
public class ExercicioDiaController {

    private final ExercicioDiaService exercicioDiaService;

    public ExercicioDiaController(ExercicioDiaService exercicioDiaService) {
        this.exercicioDiaService = exercicioDiaService;
    }

    @GetMapping("/{diaSemana}")
    public List<ExercicioDia> buscarPorDia(
            @PathVariable String diaSemana
    ) {
        return exercicioDiaService.buscarPorDia(diaSemana);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExercicioDia adicionar(
            @Valid @RequestBody ExercicioDiaRequest request
    ) {
        return exercicioDiaService.adicionar(
                request.getExercicioId(),
                request.getDiaSemana()
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        exercicioDiaService.remover(id);
    }
}
