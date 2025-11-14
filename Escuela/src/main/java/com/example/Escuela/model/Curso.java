package com.example.Escuela.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Cursos")
public class Curso {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name="id")
  private int id;

  @Column(name="nombre")
  private String nombre;

  @Column(name="duracionHoras")
  private int duracionHoras;

  @Column(name="nivel")
  private String nivel;

  @Column(name="precio")
  private double precio;

}
