package com.UPIIZ_pjr4cm1.EXAMEN1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class tabla15 {

    public static class Paciente {
        private int id;
        private String nombre;
        private int edad;
        private String genero;
        private String telefono;

        public Paciente() {}

        public Paciente(int id, String nombre, int edad, String genero, String telefono) {
            this.id = id; this.nombre = nombre; this.edad = edad; this.genero = genero; this.telefono = telefono;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public int getEdad() { return edad; }
        public void setEdad(int edad) { this.edad = edad; }
        public String getGenero() { return genero; }
        public void setGenero(String genero) { this.genero = genero; }
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
    }

    private List<Paciente> listaPacientes = new ArrayList<>(List.of(
            new Paciente(1, "Alejandro Ruiz", 34, "Masculino", "555-0001"),
            new Paciente(2, "Beatriz Gómez", 28, "Femenino", "555-0002"),
            new Paciente(3, "Carlos Medina", 45, "Masculino", "555-0003"),
            new Paciente(4, "Diana Torres", 52, "Femenino", "555-0004"),
            new Paciente(5, "Eduardo Silva", 19, "Masculino", "555-0005"),
            new Paciente(6, "Fernanda Paz", 61, "Femenino", "555-0006"),
            new Paciente(7, "Gustavo Lara", 40, "Masculino", "555-0007"),
            new Paciente(8, "Hilda Castro", 33, "Femenino", "555-0008"),
            new Paciente(9, "Ignacio Vega", 25, "Masculino", "555-0009"),
            new Paciente(10, "Jimena Ríos", 55, "Femenino", "555-0010")
    ));

    @GetMapping("/lista")
    public String index(Model model) {
        model.addAttribute("pacientes", listaPacientes);
        return "lista";
    }


    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "crear";
    }

    @PostMapping("/guardar")
    public String guardarPaciente(@ModelAttribute Paciente paciente) {
        listaPacientes.add(paciente);
        return "redirect:/lista";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") int id, Model model) {
        Paciente pacienteAEditar = null;
        for (Paciente p : listaPacientes) {
            if (p.getId() == id) {pacienteAEditar = p;
                break;
            }}
        model.addAttribute("paciente", pacienteAEditar);
        return "editar";
    }

    @PostMapping("/actualizar")
    public String actualizarPaciente(@ModelAttribute Paciente paciente) {
        for (Paciente p : listaPacientes) {
            if (p.getId() == paciente.getId()) {
                p.setNombre(paciente.getNombre());
                p.setEdad(paciente.getEdad());
                p.setGenero(paciente.getGenero());
                p.setTelefono(paciente.getTelefono());
                break;
            } //._.
        }
        return "redirect:/lista";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarFormularioEliminar(@PathVariable("id") int id, Model model) {
        Paciente pacienteAEliminar = null;
        for (Paciente p : listaPacientes) {
            if (p.getId() == id) {
                pacienteAEliminar = p;
                break;
            }
        }

        model.addAttribute("paciente", pacienteAEliminar);
        return "eliminar";
    }

    @PostMapping("/borrar")
    public String borrarPaciente(@ModelAttribute Paciente paciente) {
        listaPacientes.removeIf(p -> p.getId() == paciente.getId());
        return "redirect:/lista";
    }

}