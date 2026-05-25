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
import com.mycompany.proyecto_tres.model.Curso;
import com.mycompany.proyecto_tres.model.CursosLista;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bson.Document;
import org.bson.conversions.Bson;

/**
 *
 * @author pauda
 */
public class ServicioCurso {
    
    public static boolean grabarCurso(Curso curso) {
        try {
            // 1. Obtener la conexión a la base de datos
            MongoDatabase db = DatabaseConnection.getDatabase();

            // 2. Obtener la colección "empleados"
            MongoCollection<Document> coleccion = db.getCollection("Cursos");

            // 3. Crear el documento de MongoDB con los datos del objeto Empleado
            Document doc = new Document("Id_Curso", curso.getIdCurso())
                    .append("Nombre", curso.getNombre())
                    .append("Costo", curso.getCosto())
                    .append("EsVirtual", curso.isVirtual())
                    .append("Estado", curso.getEstado());

            // 4. Insertar el documento en la colección
            coleccion.insertOne(doc);

            System.out.println("Curso guardado correctamente: " + curso.getNombre());

        } catch (Exception e) {
            System.err.println("Error al insertar curso: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public static Curso buscarCursoId(int idBuscado) {
        
        Curso cursoBuscado = null;
        
        try {
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Cursos");
            // Creamos un filtro combinado: que el _id coincida Y que el estado sea "Activo"
            // Esto equivale en SQL a: WHERE _id = idCurso AND estado = 'Activo'
            var filtro = Filters.and(
                Filters.eq("Id_Curso", idBuscado),
                Filters.eq("Estado", "Activo")
            );

            // Buscamos el primer documento que cumpla con ese filtro
            Document docEncontrado = coleccion.find(filtro).first();

            // Si no se encontró ningún documento, retornamos null
            if (docEncontrado == null) {
                return null;
            }
            
            int idCurso = docEncontrado.getInteger("Id_Curso");
            String nombre = docEncontrado.getString("Nombre");
            double costo = docEncontrado.getDouble("Costo");
            boolean esVirtual = docEncontrado.getBoolean("EsVirtual");
            String estado = docEncontrado.getString("Estado");
        
            cursoBuscado = new Curso(idCurso, nombre, costo, esVirtual, estado);

        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return cursoBuscado;
    }
    

    public static boolean eliminarCurso(int idCurso) {
        try{
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Cursos");
        // 1. Definimos el filtro para encontrar el documento por su Llave Primaria 
            var filtro = Filters.eq("Id_Curso", idCurso);

            // 2. Definimos la operación de actualización utilizando 'Updates.set'
            // Esto cambia únicamente el valor del atributo "Estado" a "Inactivo"
            var operacion = Updates.set("Estado", "Inactivo");

            // 3. Ejecutamos la actualización en MongoDB
            var resultado = coleccion.updateOne(filtro, operacion); 
            return resultado.getModifiedCount() > 0;
        
        }catch (Exception ex) {
            System.out.println("Error! " + ex);
            return false;
        }     
    }
    
    public static List<CursosLista> listarCursos() {
        int idCurso;
        String nombreCurso;
        double costo;
        boolean isVirtual;
        String estado;
        CursosLista curso = null;
        
        List<CursosLista> cursosActivos = new ArrayList<>();

        try {
            
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Cursos");
            
            List<Document> pipeline = Arrays.asList(
            // 1. Filtrar solo cursos activos
            new Document("$match", Filters.eq("Estado", "Activo")),

            // 2. Unir con Matriculas usando el _id del curso
            new Document("$lookup", new Document("from", "Matriculas")
                    .append("localField", "_id")
                    .append("foreignField", "Curso_ref")
                    .append("as", "info_matriculas")),

            // 3. Descomponer el array de matrículas para procesarlas individualmente
            new Document("$unwind", new Document("path", "$info_matriculas")
            .append("preserveNullAndEmptyArrays", true)),

            // 4. Unir con Estudiantes usando el Estudiante_ref que está dentro de la matrícula
            new Document("$lookup", new Document("from", "Estudiantes")
                    .append("localField", "info_matriculas.Estudiante_ref")
                    .append("foreignField", "_id")
                    .append("as", "info_estudiante")),

            // 5. Descomponer el array del estudiante obtenido
            new Document("$unwind", new Document("path", "$info_estudiante")
            .append("preserveNullAndEmptyArrays", true))
            );
            
            
            for (Document doc : coleccion.aggregate(pipeline)) {
            
                // A. Atributos del Curso
                idCurso = doc.getInteger("Id_Curso");
                nombreCurso = doc.getString("Nombre");
                costo = doc.getDouble("Costo");
                isVirtual = doc.getBoolean("EsVirtual");
                estado = doc.getString("Estado");
                
                int idMatTexto = 0;
                String semestre = "Sin Matrícula";
                int docEst = 0;
                String nombreEst = "Sin Estudiante";

                // B. Atributos de la Matrícula (Se extraen del subdocumento "info_matriculas")
                if (doc.get("info_matriculas") != null) {
                    Document matDoc = (Document) doc.get("info_matriculas");
                    idMatTexto = matDoc.getInteger("Id_Matricula");
                    semestre = matDoc.getString("Semestre");
                }

                // Validamos si la matrícula tiene un estudiante amarrado
                if (doc.get("info_estudiante") != null) {
                    Document estDoc = (Document) doc.get("info_estudiante");
                    docEst = estDoc.getInteger("Doc_Estudiante");
                    nombreEst = estDoc.getString("Nombre");
                }
                
                curso = new CursosLista(idCurso, nombreCurso, costo, isVirtual, estado, idMatTexto, semestre, docEst, nombreEst);

                // Agregamos el objeto 
                cursosActivos.add(curso);
            }
            
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return cursosActivos;
    }
    
    public static boolean actualizarCurso(Curso cursoNuevo) {
        
        try{
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Cursos");
            
            // 1. Definimos el filtro para encontrar el documento por su Llave Primaria
            Bson filtro = Filters.and(
            Filters.eq("Id_Curso", cursoNuevo.getIdCurso()),
            Filters.eq("Estado", "Activo")
            );

            // 2. Combinamos las modificaciones de los 3 atributos usando Updates.combine
            Bson modificaciones = Updates.combine(
            Updates.set("Nombre", cursoNuevo.getNombre()),
            Updates.set("Costo", cursoNuevo.getCosto()),
            Updates.set("EsVirtual", cursoNuevo.isVirtual())
            );

            // 3. Ejecutamos la actualización en MongoDB
            var resultado = coleccion.updateOne(filtro, modificaciones);

            // Retorna true si se modificó el documento con éxito
            return resultado.getModifiedCount() > 0;
        
        }catch (Exception ex) {
            System.out.println("Error! " + ex);
            return false;
        }     
    }
    
    
    public static double calcularSumatoriaCostos() {
        
        double sumaTotal = 0.0;
        
        try {
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Cursos");
            
            // Filtramos para traer solo los documentos que no estén eliminados lógicamente
            Bson filtro = Filters.eq("Estado", "Activo");

            // Iteramos sobre los cursos encontrados
            for (Document doc : coleccion.find(filtro)) {
            // Usamos el casteo seguro a Number para evitar el error del Double/Integer
                if (doc.get("Costo") != null) {
                    sumaTotal += ((Number) doc.get("Costo")).doubleValue();
                }
            }
            
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return sumaTotal;
    }
    
}