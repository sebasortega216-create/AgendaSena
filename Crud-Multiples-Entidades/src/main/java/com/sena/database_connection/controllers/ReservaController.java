package com.sena.database_connection.controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sena.database_connection.dtos.ReservaDto;
import com.sena.database_connection.entities.Ambiente;
import com.sena.database_connection.entities.Reserva;
import com.sena.database_connection.services.ReservaService;

@RestController
@RequestMapping("/api")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @PostMapping("/reservas")
    public ResponseEntity<Reserva> crear(@RequestBody ReservaDto body) {
        Reserva reserva = new Reserva();
        Ambiente ambiente = new Ambiente();
        ambiente.setId(body.getAmbienteId());
        reserva.setAmbiente(ambiente);
        reserva.setNombreInstructor(body.getNombreInstructor());
        reserva.setInicio(body.getInicio());
        reserva.setFin(body.getFin());
        reserva.setNumeroAprendices(body.getNumeroAprendices());
        return ResponseEntity.status(201).body(service.crear(reserva));
    }

    @PatchMapping("/reservas/{id}/cancelar")
    public ResponseEntity<Reserva> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelar(id));
    }

    @GetMapping("/ambientes/{id}/reservas")
    public List<Reserva> reservasPorFecha(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return service.reservasPorAmbienteYFecha(id, fecha);
    }

    @GetMapping("/ambientes/disponibles")
    public List<Ambiente> disponibles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        return service.ambientesDisponibles(inicio, fin);
    }
}