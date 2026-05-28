package com.aprendiz.estudiantes.model;

import jakarta.persistence.*;

// Esta es la clase "Modelo" en el patrón MVC
// Básicamente le estamos diciendo a Spring:
// "Oye, esto es una tabla en la base de datos"
// Cada campo de aquí se convierte en una columna

@Entity                          // <-- esto hace que se cree la tabla automáticamente
@Table(name = "estudiantes")     // <-- así se va a llamar la tabla en la BD
public class Estudiante {

    @Id                          // <-- esta es la llave primaria (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incremental, como el AUTO_INCREMENT de MySQL
    private Long id;

    // estos son los campos normales, cada uno = una columna en la tabla
    private String nombre;
    private String apellido;
    private String email;
    private int edad;

    // ---- Constructores ----

    // constructor vacío - Jakarta (JPA) lo necesita sí o sí
    public Estudiante() {}

    // constructor con todos los datos (excepto el id, ese lo pone la BD)
    public Estudiante(String nombre, String apellido, String email, int edad) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.email    = email;
        this.edad     = edad;
    }

    // ---- Getters y Setters ----
    // (En el futuro podría usar Lombok para no escribir todo esto, pero por ahora así se entiende mejor)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    // toString para cuando quiero imprimir un estudiante en consola (útil para debug)
    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', apellido='" + apellido +
               "', email='" + email + "', edad=" + edad + "}";
    }
}
