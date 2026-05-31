package com.crudbase.CRUDpersonas.restcontroller;

import com.crudbase.CRUDpersonas.model.Persona;
import com.crudbase.CRUDpersonas.service.PersonaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService personaService;
    public PersonaController(PersonaService personaService){
        this.personaService = personaService;
    }

    @GetMapping
    public List<Persona> listarPersonas(){
        return personaService.buscarPersonas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Persona> buscarPorId(@PathVariable Long id) {
        Optional<Persona> p = personaService.buscarPorId(id);

        if (p.isPresent()) {
            return ResponseEntity.ok(p.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Persona crearPersona(@RequestBody Persona nuevaPersona) {
        return personaService.guardarPersona(nuevaPersona);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Persona> actualizarPersona(@PathVariable Long id, @RequestBody Persona datosNuevos) {
        try {
            Persona personaEditada = personaService.actualizarPersona(id, datosNuevos);
            return ResponseEntity.ok(personaEditada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
        boolean eliminado = personaService.borrarPersona(id);

        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
