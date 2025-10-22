package com.miportafolio.formularioweb.service;

import com.miportafolio.formularioweb.entity.Persona;
import com.miportafolio.formularioweb.repository.PersonaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    public List<Persona> listarPersonas() {
        return personaRepository.findAll();
    }

    public void guardarPersona(Persona persona) {
        personaRepository.save(persona);
    }

    public boolean eliminarPersona(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public boolean actualizarPersona(Long id, Persona personaActualizada) {
        return personaRepository.findById(id).map(persona -> {
            persona.setNombre(personaActualizada.getNombre());
            persona.setApellido(personaActualizada.getApellido());
            persona.setCorreo(personaActualizada.getCorreo());
            persona.setTelefono(personaActualizada.getTelefono());
            persona.setFechaNacimiento(personaActualizada.getFechaNacimiento());
            personaRepository.save(persona);
            return true;
        }).orElse(false);
    }

}
