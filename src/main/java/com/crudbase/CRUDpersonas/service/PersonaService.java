package com.crudbase.CRUDpersonas.service;

import com.crudbase.CRUDpersonas.model.Persona;
import com.crudbase.CRUDpersonas.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;
    public PersonaService(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }
    /*Métodos; todas las personas, obtener persona por id
     crear persona nueva, actualizar persona existente
     eliminar una persona
     * */
    public List<Persona> buscarPersonas(){
        return personaRepository.findAll();
    }

    public Optional<Persona> buscarPorId(Long id){
        return personaRepository.findById(id);
    }

    public boolean existePorId (Long id){
        return personaRepository.existsById(id);
    }

    public Persona guardarPersona(Persona persona){
        return personaRepository.save(persona);
    }

    public boolean borrarPersona(Long id){
        if(personaRepository.existsById(id)){
            personaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Persona actualizarPersona(Long id, Persona personaActualizar){
        Optional<Persona> p = personaRepository.findById(id);

        if(p.isPresent()){
            Persona personaActual = p.get();

            personaActual.setDni(personaActualizar.getDni());
            personaActual.setNombre(personaActualizar.getNombre());
            personaActual.setApellido(personaActualizar.getApellido());
            personaActual.setFechaNacimiento(personaActualizar.getFechaNacimiento());
            personaActual.setContacto(personaActualizar.getContacto());
            personaActual.setPais(personaActualizar.getPais());

            return personaRepository.save(personaActual);
        }
        else{
            throw new RuntimeException("No se encontró una persona con ID " + id);
        }
    }
 }




