package com.hospital_vm_cl.hospital_vm.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Table(name = "atencion")
@Data
public class Atencion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Date fechaAtencion;
    private Date horaAtencion;
    private Double costo;
    private String comentario;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;
}