
package com.izabelaxavier.treinosapi.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "exercicios_dias",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"exercicio_id", "dia_semana"}
                )
        }
)
public class ExercicioDia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    @Column(name = "dia_semana", nullable = false)
    private String diaSemana;

    public Long getId() {
        return id;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public void setExercicio(Exercicio exercicio) {
        this.exercicio = exercicio;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }
}
