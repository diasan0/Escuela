package com.example.Escuela.service;

import com.example.Escuela.model.Curso;
import com.example.Escuela.repository.CursoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoService {
@Autowired
  public CursoRepository cursoRepository;

public List<Curso>obtener(){
  return cursoRepository.findAll();
  }

  public Curso guardar(Curso cursoNuevo){
  if (cursoNuevo.getPrecio()<100){
    throw new IllegalArgumentException("ERROR");
  }
  return cursoRepository.save(cursoNuevo);
  }

  public Optional<Curso> BuscarPorId(Integer id){
  return cursoRepository.findById(id);
  }


  public  void eliminar(Integer id){
   cursoRepository.deleteById(id);

  }
  public List<Curso> buscarPorNivel(String nivel) {
    return cursoRepository.findByNivel(nivel);
  }

}
