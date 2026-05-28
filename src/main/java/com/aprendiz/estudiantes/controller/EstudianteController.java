package com.aprendiz.estudiantes.controller;

import com.aprendiz.estudiantes.model.Estudiante;
import com.aprendiz.estudiantes.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// *** Este es el CONTROLADOR en el patrón MVC ***
//
// REGLA DE ORO: el controlador NO tiene lógica de negocio.
// Solo hace tres cosas:
//   1. Recibir la petición del navegador
//   2. Llamar al Service (que es quien sabe qué hacer)
//   3. Decirle a Spring qué Vista mostrar
//
// Si el controlador tiene un "if", un "for", o toma decisiones
// basadas en datos → ese código está en el lugar equivocado.

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService servicio;

    // ─── LISTAR TODOS ───────────────────────────────────────────────────────
    // GET /estudiantes
    @GetMapping
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", servicio.obtenerTodos());
        model.addAttribute("titulo", "Lista de Estudiantes");
        return "estudiantes/lista";
    }

    // ─── FORMULARIO NUEVO ESTUDIANTE ─────────────────────────────────────────
    // GET /estudiantes/nuevo
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("estudiante", servicio.crearEstudianteVacio());
        model.addAttribute("titulo", "Nuevo Estudiante");
        return "estudiantes/formulario";
    }

    // ─── GUARDAR ESTUDIANTE NUEVO ────────────────────────────────────────────
    // POST /estudiantes/guardar
    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {
        servicio.guardar(estudiante);
        return "redirect:/estudiantes";
    }

    // ─── FORMULARIO EDITAR ESTUDIANTE ────────────────────────────────────────
    // GET /estudiantes/editar/1
    // Si el id no existe, el Service lanza una excepción → el controlador no decide nada
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", servicio.buscarPorIdOFallar(id));
        model.addAttribute("titulo", "Editar Estudiante");
        return "estudiantes/formulario";
    }

    // ─── ACTUALIZAR ESTUDIANTE ───────────────────────────────────────────────
    // POST /estudiantes/actualizar/1
    @PostMapping("/actualizar/{id}")
    public String actualizarEstudiante(@PathVariable Long id,
                                       @ModelAttribute Estudiante estudiante) {
        servicio.actualizar(id, estudiante);
        return "redirect:/estudiantes";
    }

    // ─── ELIMINAR ESTUDIANTE ─────────────────────────────────────────────────
    // GET /estudiantes/eliminar/1
    @GetMapping("/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Long id) {
        servicio.eliminar(id);
        return "redirect:/estudiantes";
    }

    // ─── VER DETALLE ─────────────────────────────────────────────────────────
    // GET /estudiantes/1
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", servicio.buscarPorIdOFallar(id));
        return "estudiantes/detalle";
    }
}
