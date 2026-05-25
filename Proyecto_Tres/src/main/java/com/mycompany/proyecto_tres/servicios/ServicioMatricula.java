/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_tres.servicios;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mycompany.proyecto_tres.data.DatabaseConnection;
import com.mycompany.proyecto_tres.model.Matricula;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.conversions.Bson;

/**
 *
 * @author pauda
 */
public class ServicioMatricula {
    
    public static boolean grabarMat(Matricula mat) {
        try {
            // 1. Obtener la conexión a la base de datos
            MongoDatabase db = DatabaseConnection.getDatabase();

            // 2. Obtener la colección "empleados"
            MongoCollection<Document> coleccion = db.getCollection("Matriculas");

            // 3. Crear el documento de MongoDB con los datos del objeto Empleado
            Document doc = new Document("Id_Inscripcion", mat.getIdMatricula())
                    .append("Semestre", mat.getSemestre())
                    .append("Id_Curso", mat.getIdCurso())
                    .append("Id_Estudiante", mat.getDocEst());

            // 4. Insertar el documento en la colección
            coleccion.insertOne(doc);

            System.out.println("Matricula registrada correctamente");

        } catch (Exception e) {
            System.err.println("Error al registrar matricula: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public static Matricula buscarMat(int idBuscado) {
        
        Matricula matBuscada = null;
        
        try {
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Matriculas");
            // Creamos un filtro combinado: que el _id coincida Y que el estado sea "Activo"
            // Esto equivale en SQL a: WHERE _id = idCurso AND estado = 'Activo'
            var filtro = Filters.and(
                Filters.eq("Id_Inscripcion", idBuscado),
                Filters.eq("Estado", "Activo")
            );

            // Buscamos el primer documento que cumpla con ese filtro
            Document docEncontrado = coleccion.find(filtro).first();

            // Si no se encontró ningún documento, retornamos null
            if (docEncontrado == null) {
                return null;
            }
            
            int idMat = docEncontrado.getInteger("Id_Inscripcion");
            String semestre = docEncontrado.getString("Semestre");
            int idCurso = docEncontrado.getInteger("Id_Curso");
            int docEst = docEncontrado.getInteger("Id_Estudiante");
        
            matBuscada = new Matricula(idMat, semestre, idCurso, docEst);

        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return matBuscada;
    }
    

    
    public static List<Matricula> listarMatriculas() {
        int idMat;
        String semestre;
        int idCurso;
        int docEst;
        
        Matricula matricula = null;
        
        List<Matricula> mts = new ArrayList<>();

        try {
            
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Matriculas");
            
            var filtro = Filters.eq("Estado", "Activo");
            
            for (Document doc : coleccion.find(filtro)) {
                idMat = doc.getInteger("Id_Inscripcion");
                semestre = doc.getString("Semestre");
                idCurso = doc.getInteger("Id_Curso");
                docEst = doc.getInteger("Id_Estudiante");
                
                matricula = new Matricula(idMat, semestre, idCurso, docEst);

                // Agregamos el objeto 
                mts.add(matricula);
            }
            
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return mts;
    }
    
}
