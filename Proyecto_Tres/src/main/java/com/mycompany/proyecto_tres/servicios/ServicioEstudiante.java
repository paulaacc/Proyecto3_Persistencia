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
import com.mycompany.proyecto_tres.model.Estudiante;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.conversions.Bson;

/**
 *
 * @author pauda
 */
public class ServicioEstudiante {
    
    public static boolean grabarEstudiante(Estudiante estudiante) {
        try {
            // 1. Obtener la conexión a la base de datos
            MongoDatabase db = DatabaseConnection.getDatabase();

            // 2. Obtener la colección "empleados"
            MongoCollection<Document> coleccion = db.getCollection("Estudiantes");

            // 3. Crear el documento de MongoDB con los datos del objeto Empleado
            Document doc = new Document("Doc_Estudiante", estudiante.getDocEstudiante())
                    .append("Nombre", estudiante.getNombre())
                    .append("Programa", estudiante.getPrograma())
                    .append("Promedio", estudiante.getPromedio())
                    .append("Estado", estudiante.getEstado());

            // 4. Insertar el documento en la colección
            coleccion.insertOne(doc);

            System.out.println("Curso guardado correctamente: " + estudiante.getNombre());

        } catch (Exception e) {
            System.err.println("Error al insertar curso: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public static Estudiante buscarEstudiante(int docBuscado) {
        
        Estudiante estBuscado = null;
        
        try {
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Estudiantes");
            // Creamos un filtro combinado: que el _id coincida Y que el estado sea "Activo"
            // Esto equivale en SQL a: WHERE _id = idCurso AND estado = 'Activo'
            var filtro = Filters.and(
                Filters.eq("Doc_Estudiante", docBuscado),
                Filters.eq("Estado", "Activo")
            );

            // Buscamos el primer documento que cumpla con ese filtro
            Document docEncontrado = coleccion.find(filtro).first();

            // Si no se encontró ningún documento, retornamos null
            if (docEncontrado == null) {
                return null;
            }
            
            int docEst = docEncontrado.getInteger("Doc_Estudiante");
            String nombre = docEncontrado.getString("Nombre");
            String programa = docEncontrado.getString("Programa");
            double promedio = docEncontrado.getDouble("Promedio");
            String estado = docEncontrado.getString("Estado");
        
            estBuscado = new Estudiante(docEst, nombre, programa, promedio, estado);

        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return estBuscado;
    }
    

    public static boolean eliminarEstudiante(int docBuscado) {
        try{
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Estudiantes");
        // 1. Definimos el filtro para encontrar el documento por su Llave Primaria 
            var filtro = Filters.eq("Doc_Estudiante", docBuscado);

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
    
    public static List<Estudiante> listarEstudiantes() {
        int docEst;
        String nombre;
        String programa;
        double promedio;
        String estado;
        Estudiante est = null;
        
        List<Estudiante> estActivos = new ArrayList<>();

        try {
            
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Estudiantes");
            
            var filtro = Filters.eq("Estado", "Activo");
            
            for (Document doc : coleccion.find(filtro)) {
                docEst = doc.getInteger("Doc_Estudiante");
                nombre = doc.getString("Nombre");
                programa = doc.getString("Programa");
                promedio = doc.getDouble("Promedio");
                estado = doc.getString("Estado");
                
                est = new Estudiante(docEst, nombre, programa, promedio, estado);

                // Agregamos el objeto 
                estActivos.add(est);
            }
            
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return estActivos;
    }
    
    public static boolean actualizarEst(Estudiante estNuevo) {
        
        try{
            MongoDatabase db = DatabaseConnection.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection("Estudiantes");
            
            // 1. Definimos el filtro para encontrar el documento por su Llave Primaria
            Bson filtro = Filters.and(
            Filters.eq("Doc_Estudiante", estNuevo.getDocEstudiante()),
            Filters.eq("Estado", "Activo")
            );

            // 2. Combinamos las modificaciones de los 3 atributos usando Updates.combine
            Bson modificaciones = Updates.combine(
            Updates.set("Nombre", estNuevo.getNombre()),
            Updates.set("Programa", estNuevo.getPrograma()),
            Updates.set("Promedio", estNuevo.getPromedio())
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
    
}