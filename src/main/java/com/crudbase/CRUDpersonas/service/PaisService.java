package com.crudbase.CRUDpersonas.service;

import com.crudbase.CRUDpersonas.model.Pais;
import com.crudbase.CRUDpersonas.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService (PaisRepository paisRepository){
        this.paisRepository = paisRepository;
    }

    public List<Pais> buscarPais(){
        return paisRepository.findAll();
    }

    public Optional<Pais> buscarPorId(Long id){
        return paisRepository.findById(id);
    }

}
