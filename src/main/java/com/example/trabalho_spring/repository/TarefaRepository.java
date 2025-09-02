package com.example.trabalho_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.trabalho_spring.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
