package com.hospital_vm_cl.hospital_vm.Service;

import com.hospital_vm_cl.hospital_vm.Model.Paciente;
import com.hospital_vm_cl.hospital_vm.Repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> obtenerTodos() {
        try {
            return pacienteRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("[Service - obtenerTodos] Error: " + e.getMessage());
        }
    }

    public Paciente guardar(Paciente paciente) {
        try {
            return pacienteRepository.save(paciente);
        } catch (Exception e) {
            throw new RuntimeException("[Service - guardar] Error: " + e.getMessage());
        }
    }

    public Paciente buscarPorId(int id) {
        try {
            return pacienteRepository.findById(id).orElse(null);
        } catch (Exception e) {
            throw new RuntimeException("[Service - buscarPorId] Error: " + e.getMessage());
        }
    }

    public void eliminar(int id) {
        try {
            pacienteRepository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("[Service - eliminar] Error: " + e.getMessage());
        }
    }
}