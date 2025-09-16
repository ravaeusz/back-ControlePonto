package com.controleponto.controller;

import com.controleponto.DTO.PontoDTO;
import com.controleponto.DTO.PontoMapper;
import com.controleponto.entity.PontoEntity;
import com.controleponto.service.PontoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("ponto")
public class PontoController {

    @GetMapping("/oi")
    public String boasVindas(){
        return "olá";
    }

    @Autowired
    private PontoService pontoService;


    @PostMapping("/inserir")
    public ResponseEntity<PontoDTO> inserirPonto(@RequestBody PontoDTO dto){
        PontoEntity entity = PontoMapper.toEntity(dto);
        PontoEntity save = pontoService.inserirPonto(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(PontoMapper.toDTO(save));
    }

    @GetMapping("/listar/todos")
    public ResponseEntity<?> buscarTodosOsPontos(){
        List<PontoEntity> entity = pontoService.buscarTodosOsPontos();
        if (entity.isEmpty()){
            return ResponseEntity.status((HttpStatus.NOT_FOUND)).body("Ponto não encontrado");
        }
        else {
            return ResponseEntity.status((HttpStatus.FOUND))
                    .body(entity.stream().map(PontoMapper::toDTO).collect(Collectors.toList()));
        }
    }

    @GetMapping("/listar/data")
    public ResponseEntity<?> buscarPorData(@RequestParam("data")@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate data){
        List<PontoEntity> entity = pontoService.buscarPorData(data);
        if (entity.isEmpty()){
            return ResponseEntity.status((HttpStatus.NOT_FOUND)).body("Ponto da data: " +data+ " não encontrado");
        }
        else {
            return ResponseEntity.status((HttpStatus.FOUND))
                    .body(entity.stream().map(PontoMapper::toDTO).collect(Collectors.toList()));
        }
    };

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscarPontosPorId(@PathVariable Long id){
        PontoEntity entity = pontoService.buscarPontosPorId(id);
        if (entity != null) {
            return ResponseEntity.status((HttpStatus.FOUND))
                    .body(PontoMapper.toDTO(entity));
        }
        else {
            return ResponseEntity.status((HttpStatus.NOT_FOUND))
                    .body("Ponto de id: " +id+ " não encontrado");
        }
    }

    @DeleteMapping("/excluir/{id}")
    public void deletarPontoDia(@PathVariable Long id){
        pontoService.deletarPontoDia(id);
    }

    /*@PutMapping("/atualizar/{id}")
    public PontoEntity atualizarPontoDia(@PathVariable Long id, @RequestBody PontoEntity pontoEntity){
        return pontoService.atualizarPontoDia(id, pontoEntity);
    }*/

}
