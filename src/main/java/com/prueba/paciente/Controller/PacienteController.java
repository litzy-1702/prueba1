package com.prueba.paciente.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.paciente.Model.Paciente;
import com.prueba.paciente.Service.PacienteService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/paciente")
@Validated

public class PacienteController{

    private PacienteService datos;

    public PacienteController(){
        datos = new PacienteService();
    }

   


@GetMapping("/mostrarTodo")
public ResponseEntity<List<Paciente>> mostrarTodo(){
    List<Paciente> lista = datos.mostrarTodo();
    if(lista.isEmpty())return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    return ResponseEntity.status(HttpStatus.OK).body(lista);
    

}

@PostMapping("/guardar")
public ResponseEntity<Paciente> guardarPaciente(@Valid @RequestBody Paciente pcte){
    boolean res = datos.guardarPaciente(pcte);
    if(res) return ResponseEntity.status(HttpStatus.CREATED).body(pcte);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
}

@GetMapping("/mostrarPaciente/{rut}")
public Paciente obtenerPaciente(@PathVariable("rut") String rut){
    return datos.buscarPaciente(rut);
}


@DeleteMapping("/borrarPaciente/{rut}")
public void borrarPaciente(@PathVariable("rut") String rut){
    Paciente pcte = datos.buscarPaciente(rut);
    if(pcte != null){
        datos.borrarPaciente(pcte);
    }
}


@PutMapping("/modificar/{rut}")
public ResponseEntity<?>putMethoName(@PathVariable String rut,@RequestBody Paciente pcte){
    datos.modificarPaciente(rut, pcte);
    return ResponseEntity.status(HttpStatus.OK).body(pcte);
}

















}

