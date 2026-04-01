package com.prueba.paciente.Repository;

import java.util.ArrayList;
import java.util.List;

import com.prueba.paciente.Model.Paciente;

public class PacienteRepository {


    private List<Paciente> pacientes;



    public PacienteRepository(){
        pacientes = new ArrayList<>();
    }


    public void guardar(Paciente p){
        pacientes.add(p);
    }


    public List<Paciente> mostrar(){
        return pacientes;
    }


    public Paciente buscarPaciente(String rut){
        for (Paciente pcte: pacientes) {
            if(pcte.getRut().equalsIgnoreCase(rut)){
                return pcte;
            }
            
        }
        return null;
    }



    public void borrarPaciente(Paciente pcte){
        pacientes.remove(pcte);
    }


}
