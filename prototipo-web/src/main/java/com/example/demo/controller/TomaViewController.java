
package com.example.demo.controller;

import com.example.demo.model.Toma;
import com.example.demo.service.TomaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tomas")
public class TomaViewController {

    private final TomaService tomaService;

    public TomaViewController(TomaService tomaService) {
        this.tomaService = tomaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tomas", tomaService.obtenerTodas());
        return "listTomas";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("toma", new Toma());
        return "addToma";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Toma toma) {
        tomaService.crear(toma);
        return "redirect:/tomas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        return tomaService.obtenerPorId(id)
                .map(toma -> {
                    model.addAttribute("toma", toma);
                    return "updateToma";
                })
                .orElse("redirect:/tomas");
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute Toma toma) {
        tomaService.actualizar(id, toma);
        return "redirect:/tomas";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        tomaService.borrar(id);
        return "redirect:/tomas";
    }
}
