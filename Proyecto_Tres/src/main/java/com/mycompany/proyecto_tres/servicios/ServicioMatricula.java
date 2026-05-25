/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_tres.servicios;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.model.Updates;
import com.mycompany.proyecto_tres.data.DatabaseConnection;
import com.mycompany.proyecto_tres.model.Matricula;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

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
            MongoCollection<Document> colCursos = db.getCollection("Cursos");
            MongoCollection<Document> colEstudiantes = db.getCollection("Estudiantes");
            
            // 3. Verificar existencia del Curso y obtener su ObjectId
            // Nota: Cambia "Id_Curso" si en tu colección de MongoDB ese campo se llama diferente (ej. "codigo")
            Document cursoDoc = colCursos.find(eq("Id_Curso", mat.getIdCurso())).first();
            if (cursoDoc == null) {
                System.err.println("Error: El curso con ID " + mat.getIdCurso() + " no existe.");
                return false;
            }
            ObjectId cursoObjectId = cursoDoc.getObjectId("_id");

            // 4. Verificar existencia del Estudiante y obtener su ObjectId
            // Nota: Cambia "Id_Estudiante" o "Documento" según cómo lo tengas en la base de datos
            Document estudianteDoc = colEstudiantes.find(eq("Doc_Estudiante", mat.getDocEst())).first();
            if (estudianteDoc == null) {
                System.err.println("Error: El estudiante con documento " + mat.getDocEst() + " no existe.");
                return false;
            }
            ObjectId estudianteObjectId = estudianteDoc.getObjectId("_id");

            // 3. Crear el documento de MongoDB con los datos
            Document doc = new Document("Id_Matricula", mat.getIdMatricula())
                .append("Semestre", mat.getSemestre())
                .append("Curso_ref", cursoObjectId)          
                .append("Estudiante_ref", estudianteObjectId)
                .append("Id_Curso_Texto", mat.getIdCurso())
                .append("Id_Estudiante_Texto", mat.getDocEst());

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
                Filters.eq("Id_Matricula", idBuscado)
            );

            // Buscamos el primer documento que cumpla con ese filtro
            Document docEncontrado = coleccion.find(filtro).first();

            // Si no se encontró ningún documento, retornamos null
            if (docEncontrado == null) {
                return null;
            }
            
            int idMat = docEncontrado.getInteger("Id_Matricula");
            String semestre = docEncontrado.getString("Semestre");
            int idCurso = docEncontrado.getInteger("Id_Curso_Texto");
            int docEst = docEncontrado.getInteger("Id_Estudiante_Texto");
        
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
            
            for (Document doc : coleccion.find()) {
                idMat = doc.getInteger("Id_Matricula");
                semestre = doc.getString("Semestre");
                idCurso = doc.getInteger("Id_Curso_Texto");
                docEst = doc.getInteger("Id_Estudiante_Texto");
                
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
