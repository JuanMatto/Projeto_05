package com.facul.aw.Ex02.controller;

import com.facul.aw.Ex02.model.Curso;
import com.facul.aw.Ex02.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @GetMapping
    public ResponseEntity<List<Curso>> findAll() {
        return ResponseEntity.ok(this.service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> findById(@PathVariable Long id) {
        Optional<Curso> cursoOptional = this.service.findById(id);
        return cursoOptional.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404
    }

    @PostMapping
    public ResponseEntity<Curso> save(@RequestBody Curso curso) {
        Curso saved = this.service.save(curso);
        return ResponseEntity.status(201).body(saved); // 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> update(@PathVariable Long id, @RequestBody Curso curso) {
        Optional<Curso> cursoOptional = this.service.update(id, curso);
        return cursoOptional.map(ResponseEntity::ok) // 200 OK com o curso atualizado
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        Optional<Curso> cursoOptional = this.service.deleteById(id);
        return cursoOptional.map(c -> ResponseEntity.noContent().<Void>build()) // 204 sem corpo
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404
    }
}
