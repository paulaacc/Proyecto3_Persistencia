/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_tres.model;

/**
 *
 * @author pauda
 */
public class Matricula {
    int idMatricula;
    String semestre;
    int idCurso;
    int docEst;

    public Matricula(int idMatricula, String semestre, int idCurso, int docEst) {
        this.idMatricula = idMatricula;
        this.semestre = semestre;
        this.idCurso = idCurso;
        this.docEst = docEst;
    }

    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public int getDocEst() {
        return docEst;
    }

    public void setDocEst(int docEst) {
        this.docEst = docEst;
    }

    
    
}
