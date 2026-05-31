package com.crudbase.CRUDpersonas.service;

import com.crudbase.CRUDpersonas.model.Contacto;
import com.crudbase.CRUDpersonas.repository.ContactoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoService {

    private final ContactoRepository contactoRepository;

    public ContactoService (ContactoRepository contactoRepository){
        this.contactoRepository = contactoRepository;
    }

    public List<Contacto> buscarContacto(){
        return contactoRepository.findAll();
    }

    public Optional<Contacto> buscarPorId(Long id){
        return contactoRepository.findById(id);
    }

    public Contacto guardarContacto(Contacto contacto){
        return contactoRepository.save(contacto);
    }

    public boolean eliminarContacto(Long id){
        if(contactoRepository.existsById(id)==true){
            contactoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
