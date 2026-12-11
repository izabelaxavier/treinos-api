
package com.izabelaxavier.treinosapi.repository;

import com.izabelaxavier.treinosapi.model.ExercicioDia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExercicioDiaRepository extends JpaRepository<ExercicioDia, Long> {

    List<ExercicioDia> findByDiaSemanaIgnoreCase(String diaSemana);

    boolean existsByExercicioIdAndDiaSemanaIgnoreCase(
            Long exercicioId,
            String diaSemana
    );
}
