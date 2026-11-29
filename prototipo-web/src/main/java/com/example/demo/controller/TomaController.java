
package com.example.demo.controller;

import com.example.demo.model.Toma;
import com.example.demo.service.TomaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tomas")
public class TomaController {

    private final TomaService tomaService;

    public TomaController(TomaService tomaService) {
        this.tomaService = tomaService;
    }

    @GetMapping
    public List<Toma> obtenerTodas() {
        return tomaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Toma> obtenerPorId(@PathVariable Long id) {
        return tomaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Toma crear(@RequestBody Toma toma) {
        return tomaService.crear(toma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Toma> actualizar(
            @PathVariable Long id,
            @RequestBody Toma toma) {

        return tomaService.actualizar(id, toma)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (tomaService.borrar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
