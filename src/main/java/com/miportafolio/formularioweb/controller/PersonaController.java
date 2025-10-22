package com.miportafolio.formularioweb.controller;

import com.miportafolio.formularioweb.entity.Persona;
import com.miportafolio.formularioweb.service.PersonaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public List<Persona> listarPersonas() {
        return personaService.listarPersonas();
    }

    @PostMapping
    public Persona guardarPersona(@RequestBody Persona persona) {
        personaService.guardarPersona(persona);
        return persona;
    }

    @PutMapping("/{id}")
    public String actualizarPersona(@PathVariable Long id, @RequestBody Persona persona) {
        boolean actualizado = personaService.actualizarPersona(id, persona);
        if (actualizado) {
            return "Persona actualizada correctamente.";
        } else {
            return "Persona no encontrada.";
        }
    }

    @DeleteMapping("/{id}")
    public String eliminarPersona(@PathVariable Long id) {
        boolean eliminado = personaService.eliminarPersona(id);
        if (eliminado) {
            return "Persona eliminada correctamente.";
        } else {
            return "Persona no encontrada.";
        }
    }

}
