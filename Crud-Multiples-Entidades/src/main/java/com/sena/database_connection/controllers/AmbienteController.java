package com.sena.database_connection.controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sena.database_connection.dtos.AmbienteDto;
import com.sena.database_connection.entities.Ambiente;
import com.sena.database_connection.services.AmbienteService;

@RestController
@RequestMapping("/api/ambientes")
public class AmbienteController {

    private final AmbienteService service;

    public AmbienteController(AmbienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Ambiente> crear(@RequestBody AmbienteDto body) {
        Ambiente ambiente = new Ambiente();
        ambiente.setNombre(body.getNombre());
        ambiente.setTipo(body.getTipo());
        ambiente.setCapacidad(body.getCapacidad());
        ambiente.setActivo(body.getActivo() != null ? body.getActivo() : true);
        return ResponseEntity.status(201).body(service.crear(ambiente));
    }

    @GetMapping
    public List<Ambiente> listar() {
        return service.obtenerTodos();
    }
}