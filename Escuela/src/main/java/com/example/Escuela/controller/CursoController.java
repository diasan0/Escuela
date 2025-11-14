package com.example.Escuela.controller;

import com.example.Escuela.model.Curso;
import com.example.Escuela.service.CursoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cursos")
public class CursoController {

  @Autowired
  public CursoService cursoService;

  @GetMapping("/obtener")
  public ResponseEntity<List<Curso>> obtener() {
    List<Curso> cursos = cursoService.obtener();
    return ResponseEntity.ok(cursos);
  }

  @PostMapping("/agregar")
  public ResponseEntity<?> guardar(@RequestBody Curso curso) {
    try{
    Curso nuevo = cursoService.guardar(curso);
    return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
  }catch(IllegalArgumentException e)
  {
    return ResponseEntity.badRequest().body(e.getMessage());
  }
  }

  @PutMapping("/actualizar/{id}")
  public ResponseEntity<Curso>actualizar(@PathVariable Integer id,@RequestBody Curso cursonuevo){
    return cursoService.BuscarPorId(id).map(cursoexistente->{
      cursoexistente.setNombre(cursonuevo.getNombre());
      cursoexistente.setNivel(cursonuevo.getNivel());
      cursoexistente.setDuracionHoras(cursonuevo.getDuracionHoras());
      cursoexistente.setPrecio(cursonuevo.getPrecio());

      Curso actualizado=cursoService.guardar(cursoexistente);
      return ResponseEntity.ok(actualizado);
    }).orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).build());
  }
@DeleteMapping("/eliminar/{id}")
  public ResponseEntity<String>eliminar(@PathVariable Integer id){
    return cursoService.BuscarPorId(id).map(curso -> {
      cursoService.eliminar(id);
      return ResponseEntity.ok("ELIMINADO");
    }).orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).body("NO ENCONTRADO"));
  }
  @PatchMapping("/{id}")
  public ResponseEntity<Curso>actualizacionParcial(@PathVariable Integer id,@RequestBody Curso nuevo){
    return cursoService.BuscarPorId(id).map(cursoexistente ->{
      cursoexistente.setDuracionHoras(nuevo.getDuracionHoras());
      Curso actualizado=cursoService.guardar(cursoexistente);
      return ResponseEntity.ok(actualizado);
    } ).orElseGet(()->ResponseEntity.status(HttpStatus.NOT_FOUND).build());
  }
  @GetMapping("/nivel/{nivel}")
  public ResponseEntity<List<Curso>>buscarPorNivel(@PathVariable String nivel){
 List<Curso>cursosNivel =  cursoService.buscarPorNivel(nivel);
 if(cursosNivel.isEmpty()){
   return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
 }
     return ResponseEntity.ok(cursosNivel);

  }
}
