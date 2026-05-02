package com.hospital_vm_cl.hospital_vm.Repository;

import com.hospital_vm_cl.hospital_vm.Model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
    // Hereda métodos como save(), findAll(), findById(), deleteById()
}