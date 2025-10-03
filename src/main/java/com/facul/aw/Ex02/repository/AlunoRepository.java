package com.facul.aw.Ex02.repository;

import com.facul.aw.Ex02.model.Aluno;
import com.facul.aw.Ex02.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // Lista apenas alunos ativos
    List<Aluno> findByAtivoTrue();

    // Lista alunos por curso
    List<Aluno> findByCurso(Curso curso);

    // Lista todos ordenados por nome
    List<Aluno> findAllByOrderByNomeAsc();
}
