package com.practicos.ejercicio2.controlador;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.practicos.ejercicio2.modelos.Paciente;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/pacientes")
public class PacienteControlador {
    
    private List<Paciente> pacientes = new ArrayList<>();

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente crearPaciente(@RequestBody Paciente paciente){

        pacientes.add(paciente);
        return paciente;
    }

    @GetMapping
    public List<Paciente> obtenerPacientes(){
        return pacientes;
    }

    @GetMapping("/menores")
    public List<Paciente> obtenerMenores() {
        List<Paciente> menores = new ArrayList<>();

        for (Paciente p : pacientes) {
            int edad = Period.between(p.getFechaNacimiento(), LocalDate.now()).getYears();

            if (edad < 18) {
                menores.add(p);
            }
        }

        return menores;
    }


}

