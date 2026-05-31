package com.crudbase.CRUDpersonas.restcontroller;


import com.crudbase.CRUDpersonas.model.Pais;
import com.crudbase.CRUDpersonas.service.PaisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/paises")
public class PaisController {

    private final PaisService paisService;
    public PaisController(PaisService paisService){
        this.paisService = paisService;
    }

    @GetMapping
    public List<Pais> listarPaises(){
        return paisService.buscarPais();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pais> buscarPorId(@PathVariable Long id){
        Optional<Pais> p = paisService.buscarPorId(id);

        if(p.isPresent()){
            return ResponseEntity.ok(p.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }

    }
}
