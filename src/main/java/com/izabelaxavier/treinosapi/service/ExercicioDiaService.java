
package com.izabelaxavier.treinosapi.service;

import com.izabelaxavier.treinosapi.model.Exercicio;
import com.izabelaxavier.treinosapi.model.ExercicioDia;
import com.izabelaxavier.treinosapi.repository.ExercicioDiaRepository;
import com.izabelaxavier.treinosapi.repository.ExercicioRepository;
import com.izabelaxavier.treinosapi.exception.RecursoNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ExercicioDiaService {

    private static final List<String> DIAS_DA_SEMANA = List.of(
            "SEGUNDA",
            "TERCA",
            "QUARTA",
            "QUINTA",
            "SEXTA",
            "SABADO",
            "DOMINGO"
    );

    private final ExercicioDiaRepository exercicioDiaRepository;
    private final ExercicioRepository exercicioRepository;

    public ExercicioDiaService(
            ExercicioDiaRepository exercicioDiaRepository,
            ExercicioRepository exercicioRepository
    ) {
        this.exercicioDiaRepository = exercicioDiaRepository;
        this.exercicioRepository = exercicioRepository;
    }

    public List<ExercicioDia> buscarPorDia(String diaSemana) {
        String dia = validarDia(diaSemana);

        return exercicioDiaRepository.findByDiaSemanaIgnoreCase(dia);
    }

    public ExercicioDia adicionar(Long exercicioId, String diaSemana) {
        String dia = validarDia(diaSemana);

        Exercicio exercicio = exercicioRepository.findById(exercicioId)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException("Exercício não encontrado")
                );

        boolean jaExiste = exercicioDiaRepository
                .existsByExercicioIdAndDiaSemanaIgnoreCase(exercicioId, dia);

        if (jaExiste) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este exercício já está cadastrado neste dia."
            );
        }

        ExercicioDia exercicioDia = new ExercicioDia();
        exercicioDia.setExercicio(exercicio);
        exercicioDia.setDiaSemana(dia);

        return exercicioDiaRepository.save(exercicioDia);
    }

    public void remover(Long id) {
        ExercicioDia associacao = exercicioDiaRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Associação de exercício e dia não encontrada"
                        )
                );

        exercicioDiaRepository.delete(associacao);
    }

    private String validarDia(String diaSemana) {
        String dia = diaSemana.trim().toUpperCase();

        if (!DIAS_DA_SEMANA.contains(dia)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Dia inválido. Informe um dia da semana válido."
            );
        }

        return dia;
    }
}
