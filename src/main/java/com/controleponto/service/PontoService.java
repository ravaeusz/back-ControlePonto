package com.controleponto.service;

import com.controleponto.entity.PontoEntity;
import com.controleponto.repository.PontoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PontoService {

    @Autowired
    private PontoRepository pontoRepository;

    public PontoEntity inserirPonto(PontoEntity pontoEntity){
        return pontoRepository.save(pontoEntity);
    }

    public List<PontoEntity> buscarTodosOsPontos(){
      return pontoRepository.findAllOrderByDataRegistroAsc();
    };

    public List<PontoEntity> buscarPorData(LocalDate data){ return pontoRepository.findByDate(data);}

    public PontoEntity buscarPontosPorId(Long id){
        Optional<PontoEntity> pontoDoDia = pontoRepository.findById(id);
        return pontoDoDia.orElse(null);
    }

    public void deletarPontoDia(Long id){
        pontoRepository.deleteById(id);
    }

   /* public PontoEntity atualizarPontoDia( Long id, PontoEntity pontoEntity){
        if(pontoRepository.existsById(id)){
            pontoEntity.getClass().get
            return pontoRepository.save(pontoEntity);
        }
        else {
            return null;
        }
        }
    */


}
