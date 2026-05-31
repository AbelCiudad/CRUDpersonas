package com.crudbase.CRUDpersonas.restcontroller;

import com.crudbase.CRUDpersonas.model.Contacto;
import com.crudbase.CRUDpersonas.service.ContactoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contactos")
public class ContactoController {

    private final ContactoService contactoService;
    public ContactoController (ContactoService contactoService){
        this.contactoService = contactoService;
    }

    @GetMapping
    public List<Contacto> listarContactos(){
        return contactoService.buscarContacto();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contacto> buscarPorId(@PathVariable Long id){
        Optional<Contacto> c = contactoService.buscarPorId(id);

        if(c.isPresent()){
            return ResponseEntity.ok(c.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Contacto crearContacto(@RequestBody Contacto nuevoContacto){
        return contactoService.guardarContacto(nuevoContacto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable Long id){
        boolean eliminado = contactoService.eliminarContacto(id);

        if(eliminado){
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

}
