package com.controleponto.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "ponto")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class PontoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_registro")
    private LocalDate data;

    @Column(name = "inicio_manha")
    private LocalTime inicioManha;

    @Column(name = "final_manha")
    private LocalTime finalManha;

    @Column(name = "inicio_tarde")
    private LocalTime inicioTarde;

    @Column(name = "final_tarde")
    private LocalTime finalTarde;



}
