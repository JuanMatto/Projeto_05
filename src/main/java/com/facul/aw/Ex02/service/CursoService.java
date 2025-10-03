package com.facul.aw.Ex02.service;

import com.facul.aw.Ex02.model.Curso;
import com.facul.aw.Ex02.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public List<Curso> findAll(){
        return this.repository.findAll();
    }

    public Optional<Curso> findById(Long id){
        return this.repository.findById(id);
    }

    public Curso save(Curso curso){
        return this.repository.save(curso);
    }

    public Optional<Curso> update(Long id, Curso curso){
        Optional<Curso> cursoOptional = this.repository.findById(id);

        if(cursoOptional.isPresent()){
            cursoOptional.get().setNome(curso.getNome());
            this.repository.save(cursoOptional.get());
        }

        return cursoOptional;
    }

    public Optional<Curso> deleteById(Long id){
        Optional<Curso> cursoOptional = this.repository.findById(id);

        if(cursoOptional.isPresent()) {
            this.repository.deleteById(id);
        }

        return cursoOptional;
    }
}
