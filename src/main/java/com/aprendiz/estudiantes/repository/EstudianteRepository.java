package com.aprendiz.estudiantes.repository;

import com.aprendiz.estudiantes.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Esta interfaz es la que habla con la base de datos
// Lo más loco de Spring es que NO tenemos que escribir ningún método
// Solo con extender JpaRepository ya tenemos:
//   - findAll()        → trae todos los estudiantes
//   - findById(id)     → busca uno por su id
//   - save(objeto)     → guarda o actualiza un estudiante
//   - deleteById(id)   → borra por id
//   - count()          → cuántos hay en total
//   - y muchos más...
//
// El primer parámetro <Estudiante> dice qué entidad maneja
// El segundo <Long> dice qué tipo es el ID

@Repository  // le avisamos a Spring que esto es un repositorio
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    // Si necesitamos buscar por email podemos declarar el método así
    // y Spring sabe cómo construir el SQL solito (magia!)
    // Estudiante findByEmail(String email);

    // También podemos buscar por nombre ignorando mayúsculas/minúsculas
    // List<Estudiante> findByNombreIgnoreCase(String nombre);

    // Por ahora no necesitamos nada extra, con los métodos heredados nos sobra
}
