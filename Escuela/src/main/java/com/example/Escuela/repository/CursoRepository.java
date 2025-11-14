package com.example.Escuela.repository;

import com.example.Escuela.model.Curso;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso,Integer> {
  List<Curso> findByNivel(String nivel);

}
