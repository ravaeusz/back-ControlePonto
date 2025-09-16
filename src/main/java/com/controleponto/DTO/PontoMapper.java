package com.controleponto.DTO;

import com.controleponto.entity.PontoEntity;

public class PontoMapper {

    public static PontoDTO toDTO(PontoEntity entity){
        return new PontoDTO(
                entity.getData(),
                entity.getInicioManha(),
                entity.getFinalManha(),
                entity.getInicioTarde(),
                entity.getFinalTarde()
        );
    }

    public static PontoEntity toEntity(PontoDTO dto){
        return new PontoEntity(
                null,
                dto.getData(),
                dto.getInicioManha(),
                dto.getFinalManha(),
                dto.getInicioTarde(),
                dto.getFinalTarde()
        );
    }


}
