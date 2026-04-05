package com.alkemy.springedumanager.controller;

import com.alkemy.springedumanager.model.Curso;
import com.alkemy.springedumanager.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        return "cursos/lista";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String mostrarFormulario(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("titulo", "Nuevo Curso");
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    @PreAuthorize("hasRole('ADMIN')")
    public String guardar(@Valid @ModelAttribute("curso") Curso curso,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", curso.getId() == null ? "Nuevo Curso" : "Editar Curso");
            return "cursos/formulario";
        }
        cursoService.guardar(curso);
        flash.addFlashAttribute("success", "Curso guardado correctamente.");
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return cursoService.buscarPorId(id)
                .map(c -> {
                    model.addAttribute("curso", c);
                    model.addAttribute("titulo", "Editar Curso");
                    return "cursos/formulario";
                })
                .orElseGet(() -> {
                    flash.addFlashAttribute("error", "Curso no encontrado.");
                    return "redirect:/cursos";
                });
    }

    @GetMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        cursoService.buscarPorId(id).ifPresentOrElse(
                c -> {
                    cursoService.eliminar(id);
                    flash.addFlashAttribute("success", "Curso eliminado.");
                },
                () -> flash.addFlashAttribute("error", "Curso no encontrado.")
        );
        return "redirect:/cursos";
    }
}
