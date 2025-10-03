package com.facul.aw.Ex02.service;

import com.facul.aw.Ex02.model.Aluno;
import com.facul.aw.Ex02.model.Curso;
import com.facul.aw.Ex02.repository.AlunoRepository;
import com.facul.aw.Ex02.repository.CursoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public AlunoService(AlunoRepository alunoRepository, CursoRepository cursoRepository) {
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }


    public List<Aluno> findAll() {
        return alunoRepository.findAll();
    }

    public Optional<Aluno> findById(Long id) {
        return alunoRepository.findById(id);
    }

    public Aluno save(Aluno aluno) {
        // garante que o curso exista
        if (aluno.getCurso() != null) {
            Curso curso = cursoRepository.findById(aluno.getCurso().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
            aluno.setCurso(curso);
        }
        return alunoRepository.save(aluno);
    }

    public Aluno update(Long id, Aluno alunoAtualizado) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado"));

        aluno.setNome(alunoAtualizado.getNome());
        aluno.setEmail(alunoAtualizado.getEmail());

        if (alunoAtualizado.getCurso() != null) {
            Curso curso = cursoRepository.findById(alunoAtualizado.getCurso().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
            aluno.setCurso(curso);
        }

        return alunoRepository.save(aluno);
    }

    public Aluno deleteById(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado"));
        alunoRepository.delete(aluno);
        return aluno;
    }

    public List<Aluno> findAtivos() {
        return alunoRepository.findByAtivoTrue();
    }

    public List<Aluno> findByCurso(Long cursoId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
        return alunoRepository.findByCurso(curso);
    }

    public List<Aluno> findAllOrderByNome() {
        return alunoRepository.findAllByOrderByNomeAsc();
    }

    public Aluno alterarCursoAluno(Long alunoId, Long cursoId) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id " + alunoId));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id " + cursoId));

        aluno.setCurso(curso);
        return alunoRepository.save(aluno);
    }
}
