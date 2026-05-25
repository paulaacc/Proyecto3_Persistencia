/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_tres.model;

/**
 *
 * @author pauda
 */
public class CursosLista {
    int idCurso;
    String nombre;
    double costo;
    boolean virtual;
    String estadoCurso;
    int idMat;
    String semestre;
    int docEstud;
    String nombreEst;

    public CursosLista(int idCurso, String nombre, double costo, boolean virtual, String estadoCurso, int idMat, String semestre, int docEstud, String nombreEst) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.costo = costo;
        this.virtual = virtual;
        this.estadoCurso = estadoCurso;
        this.idMat = idMat;
        this.semestre = semestre;
        this.docEstud = docEstud;
        this.nombreEst = nombreEst;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public boolean isVirtual() {
        return virtual;
    }

    public void setVirtual(boolean virtual) {
        this.virtual = virtual;
    }

    public String getEstadoCurso() {
        return estadoCurso;
    }

    public void setEstadoCurso(String estadoCurso) {
        this.estadoCurso = estadoCurso;
    }

    public int getIdMat() {
        return idMat;
    }

    public void setIdMat(int idMat) {
        this.idMat = idMat;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public int getDocEstud() {
        return docEstud;
    }

    public void setDocEstud(int docEstud) {
        this.docEstud = docEstud;
    }

    public String getNombreEst() {
        return nombreEst;
    }

    public void setNombreEst(String nombreEst) {
        this.nombreEst = nombreEst;
    }
    
    
}
