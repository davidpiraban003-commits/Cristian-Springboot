package com.aprendiz.estudiantes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Esta es la clase que arranca toda la aplicación
// @SpringBootApplication hace tres cosas en una:
//   1. @Configuration        → declara que aquí hay configuración de Spring
//   2. @EnableAutoConfiguration → Spring configura automáticamente todo lo que detecta
//   3. @ComponentScan        → escanea el paquete buscando @Controller, @Service, etc.

@SpringBootApplication
public class EstudiantesApplication {

    public static void main(String[] args) {
        // Este método arranca el servidor embebido (Tomcat)
        // Después de ejecutarlo podemos abrir: http://localhost:8080/estudiantes
        SpringApplication.run(EstudiantesApplication.class, args);
        System.out.println("\n✅ Aplicación iniciada correctamente");
        System.out.println("👉 Abre tu navegador en: http://localhost:8080/estudiantes");
        System.out.println("🗄️  Consola H2 (base de datos): http://localhost:8080/h2-console\n");
    }
}
