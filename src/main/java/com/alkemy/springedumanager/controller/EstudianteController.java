package com.alkemy.springedumanager.controller;

import com.alkemy.springedumanager.model.Estudiante;
import com.alkemy.springedumanager.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("estudiantes", estudianteService.listarTodos());
        return "estudiantes/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("titulo", "Nuevo Estudiante");
        return "estudiantes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("estudiante") Estudiante estudiante,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", estudiante.getId() == null ? "Nuevo Estudiante" : "Editar Estudiante");
            return "estudiantes/formulario";
        }
        estudianteService.guardar(estudiante);
        flash.addFlashAttribute("success", "Estudiante guardado correctamente.");
        return "redirect:/estudiantes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return estudianteService.buscarPorId(id)
                .map(e -> {
                    model.addAttribute("estudiante", e);
                    model.addAttribute("titulo", "Editar Estudiante");
                    return "estudiantes/formulario";
                })
                .orElseGet(() -> {
                    flash.addFlashAttribute("error", "Estudiante no encontrado.");
                    return "redirect:/estudiantes";
                });
    }

    @GetMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        estudianteService.buscarPorId(id).ifPresentOrElse(
                e -> {
                    estudianteService.eliminar(id);
                    flash.addFlashAttribute("success", "Estudiante eliminado.");
                },
                () -> flash.addFlashAttribute("error", "Estudiante no encontrado.")
        );
        return "redirect:/estudiantes";
    }
}
