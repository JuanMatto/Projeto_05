package com.facul.aw.Ex02.controller;

import com.facul.aw.Ex02.model.Aluno;
import com.facul.aw.Ex02.model.Curso;
import com.facul.aw.Ex02.repository.CursoRepository;
import com.facul.aw.Ex02.service.AlunoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoService service;

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public ResponseEntity<List<Aluno>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Aluno>> findAtivos() {
        return ResponseEntity.ok(service.findAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> findById(@PathVariable Long id) {
        Optional<Aluno> alunoOptional = service.findById(id);
        return alunoOptional.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Aluno>> findByCurso(@PathVariable Long cursoId) {
        Optional<Curso> cursoOpt = cursoRepository.findById(cursoId);
        return cursoOpt.map(curso -> ResponseEntity.ok(service.findByCurso(curso.getId()))).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/ordenar/nome")
    public ResponseEntity<List<Aluno>> findAllOrderByNome() {
        return ResponseEntity.ok(service.findAllOrderByNome());
    }

    @PostMapping
    public ResponseEntity<Aluno> save(@RequestBody Aluno aluno) {
        Aluno saved = service.save(aluno);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> update(@PathVariable Long id, @RequestBody Aluno aluno) {
        Optional<Aluno> updated = Optional.ofNullable(service.update(id, aluno));
        return updated.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        Optional<Aluno> deleted = Optional.ofNullable(service.deleteById(id));
        return deleted.map(a -> ResponseEntity.noContent().<Void>build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{alunoId}/curso/{cursoId}")
    public ResponseEntity<Aluno> alterarCurso(
            @PathVariable Long alunoId,
            @PathVariable Long cursoId) {
        Aluno alunoAlterado = service.alterarCursoAluno(alunoId, cursoId);
        return ResponseEntity.ok(alunoAlterado);
    }
}
