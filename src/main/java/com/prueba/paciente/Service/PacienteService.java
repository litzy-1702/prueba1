package com.prueba.paciente.Service;

import java.util.List;

import com.prueba.paciente.Model.Paciente;
import com.prueba.paciente.Repository.PacienteRepository;

public class PacienteService {
    private PacienteRepository repository;



    public PacienteService(){
        repository = new PacienteRepository();
    }


    public boolean guardarPaciente(Paciente pcte){
        repository.guardar(pcte);
        return true;
    }


    public List<Paciente> mostrarTodo(){
        return repository.mostrar();
    }


    public void borrarPaciente(Paciente pcte){
        repository.borrarPaciente(pcte);
    }

    public Paciente buscarPaciente(String rut){
        return repository.buscarPaciente(rut);
    }


    public void modificarPaciente(String rut, Paciente pcte){
        Paciente paciente = buscarPaciente(rut);
        paciente.setNombre(pcte.getNombre());
        paciente.setRut(pcte.getRut());
        paciente.setEdad(pcte.getEdad());
        paciente.setTipoAtencion(pcte.getTipoAtencion());
        paciente.setEstadoSolicitud(pcte.getEstadoSolicitud());
        paciente.setFechaIngreso(pcte.getFechaIngreso());
        paciente.setNivelPrioridad(pcte.getNivelPrioridad());
    }











































   

}
















