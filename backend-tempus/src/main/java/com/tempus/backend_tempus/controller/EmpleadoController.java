package com.tempus.backend_tempus.controller;


import com.tempus.backend_tempus.model.Empleado;

import com.tempus.backend_tempus.repository.EmpleadoRepository;

import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*")
public class EmpleadoController {

  private final EmpleadoRepository empleadoRepository;

  public EmpleadoController(EmpleadoRepository empleadoRepository) {
    this.empleadoRepository = empleadoRepository;
  }

  @GetMapping
  public List<Empleado> listarEmpleados() {
    return empleadoRepository.findAll();
  }

  @PostMapping
  public Empleado registrarEmpleado(@RequestBody Empleado empleado) {
    return empleadoRepository.save(empleado);
  }
  
}