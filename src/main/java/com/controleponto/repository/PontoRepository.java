package com.controleponto.repository;

import com.controleponto.entity.PontoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PontoRepository extends JpaRepository<PontoEntity, Long> {

    @Query(value = "SELECT * from ponto ORDER BY DATA_REGISTRO ASC ", nativeQuery = true)
    List<PontoEntity> findAllOrderByDataRegistroAsc();

    @Query(value = "SELECT * FROM ponto WHERE DATA_REGISTRO >= :data ORDER BY DATA_REGISTRO ASC ", nativeQuery = true)
    List<PontoEntity> findByDate(@Param("data") LocalDate data);
}
