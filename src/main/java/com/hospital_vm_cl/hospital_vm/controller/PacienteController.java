package com.hospital_vm_cl.hospital_vm.controller;

import com.hospital_vm_cl.hospital_vm.Model.Paciente;
import com.hospital_vm_cl.hospital_vm.Service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<?> getall() {
        try {
            List<Paciente> lista = pacienteService.obtenerTodos();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("[Controller - getall] Error: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Paciente paciente) {
        try {
            Paciente nuevo = pacienteService.guardar(paciente);
            return ResponseEntity.status(201).body(nuevo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("[Controller - crear] Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerUno(@PathVariable int id) {
        try {
            Paciente p = pacienteService.buscarPorId(id);
            if (p != null) return ResponseEntity.ok(p);
            return ResponseEntity.status(404).body("Paciente no encontrado");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("[Controller - obtenerUno] Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            pacienteService.eliminar(id);
            return ResponseEntity.ok("Paciente eliminado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("[Controller - eliminar] Error: " + e.getMessage());
        }
    }
}