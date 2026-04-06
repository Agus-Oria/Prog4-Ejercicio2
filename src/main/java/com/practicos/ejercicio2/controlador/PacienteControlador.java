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
import org.springframework.web.bind.annotation.RequestBody;

import com.practicos.ejercicio2.modelos.Paciente;

@RestController
@RequestMapping("/pacientes")
public class PacienteControlador {
    
    private List<Paciente> pacientes = new ArrayList<>();

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente crearPaciente(@RequestBody Paciente paciente){

        validarPaciente(paciente);

        if (buscarPorDni(paciente.getDni()) != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un paciente con el dni: " + paciente.getDni()
            );
        }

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

    private Paciente buscarPorDni(Integer dni) {
    for (Paciente paciente : pacientes) {
        if (paciente.getDni().equals(dni)) {
            return paciente;
        }
    }
    return null;
}

    private void validarPaciente(Paciente paciente) {

    if (paciente == null) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe enviar los datos del paciente");
    }

    if (paciente.getId() < 1) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es menor a 1");
    }

    if (paciente.getDni() < 1) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El DNI es menor a 1");
    }

    if (paciente.getNombre() == null || paciente.getNombre().isBlank()) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
    }

    if (paciente.getApellido() == null || paciente.getApellido().isBlank()) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El apellido es obligatorio");
    }

    if (paciente.getFechaNacimiento() == null) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha de nacimiento es obligatoria");
    }
}

}

