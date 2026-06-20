package com.tempus.backend_tempus.model;


import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;


@Entity

public class Empleado {


  @Id

  @GeneratedValue(strategy = GenerationType.IDENTITY)

  private Long id;


  private String nombres;

  private String apellidos;

  private String correo;

  private String area;


  public Empleado() {

  }


  public Empleado(String nombres, String apellidos, String correo, String area) {

    this.nombres = nombres;

    this.apellidos = apellidos;

    this.correo = correo;

    this.area = area;

  }


  public Long getId() {

    return id;

  }


  public String getNombres() {

    return nombres;

  }


  public String getApellidos() {

    return apellidos;

  }


  public String getCorreo() {

    return correo;

  }


  public String getArea() {

    return area;

  }


  public void setId(Long id) {

    this.id = id;

  }


  public void setNombres(String nombres) {

    this.nombres = nombres;

  }


  public void setApellidos(String apellidos) {

    this.apellidos = apellidos;

  }


  public void setCorreo(String correo) {

    this.correo = correo;

  }


  public void setArea(String area) {

    this.area = area;

  }

}