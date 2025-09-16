package com.controleponto.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PontoDTO {

    private LocalDate data;
    private LocalTime inicioManha;
    private LocalTime finalManha;
    private LocalTime inicioTarde;
    private LocalTime finalTarde;

}
