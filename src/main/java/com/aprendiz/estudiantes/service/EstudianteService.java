package com.aprendiz.estudiantes.service;

import com.aprendiz.estudiantes.model.Estudiante;
import com.aprendiz.estudiantes.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// El Service es donde vive TODA la lógica de negocio.
// El controlador no decide nada, solo llama métodos de aquí.
// Si algo puede salir mal (id inexistente, email repetido, etc.)
// es este Service quien lo detecta y lanza la excepción.

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repositorio;

    // Devuelve todos los estudiantes de la BD
    public List<Estudiante> obtenerTodos() {
        return repositorio.findAll();
    }

    // Crea un objeto Estudiante vacío para el formulario de "nuevo"
    // Parece trivial, pero si mañana el modelo cambia (campos con valor por defecto,
    // lógica de inicialización, etc.), solo tocamos aquí, no el controlador
    public Estudiante crearEstudianteVacio() {
        return new Estudiante();
    }

    // Busca por ID y FALLA si no existe — la decisión de qué hacer si no existe
    // ya NO está en el controlador, está aquí
    public Estudiante buscarPorIdOFallar(Long id) {
        return repositorio.findById(id)
            .orElseThrow(() -> new RuntimeException("No existe ningún estudiante con id: " + id));
    }

    // Guarda un estudiante nuevo en la BD
    public Estudiante guardar(Estudiante estudiante) {
        return repositorio.save(estudiante);
    }

    // Actualiza los datos de un estudiante existente
    // Toda la lógica de "traer el existente y pisarle los campos" queda aquí
    public Estudiante actualizar(Long id, Estudiante datosNuevos) {
        Estudiante existente = buscarPorIdOFallar(id);  // reutilizamos el método de arriba
        existente.setNombre(datosNuevos.getNombre());
        existente.setApellido(datosNuevos.getApellido());
        existente.setEmail(datosNuevos.getEmail());
        existente.setEdad(datosNuevos.getEdad());
        return repositorio.save(existente);
    }

    // Elimina un estudiante por ID
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
