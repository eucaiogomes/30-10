package com.muscidot.senai.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;

    private LocalDateTime dataHora;

    private String status; // "AGENDADO" ou "CANCELADO"

    private LocalDateTime dataCriacao;

    private LocalDateTime dataCancelamento;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;
}
