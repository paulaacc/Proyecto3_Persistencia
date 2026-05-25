/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_tres.model;

/**
 *
 * @author pauda
 */
public class Estudiante {
    int docEstudiante;
    String nombre;
    String programa;
    double promedio;
    String estado;

    public Estudiante(int docEstudiante, String nombre, String programa, double promedio, String estado) {
        this.docEstudiante = docEstudiante;
        this.nombre = nombre;
        this.programa = programa;
        this.promedio = promedio;
        this.estado = estado;
    }

    public int getDocEstudiante() {
        return docEstudiante;
    }

    public void setDocEstudiante(int docEstudiante) {
        this.docEstudiante = docEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    
}
