/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.miportafolio.formularioweb.repository;

import com.miportafolio.formularioweb.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author User
 */
public interface PersonaRepository extends JpaRepository<Persona, Long>{
    
}