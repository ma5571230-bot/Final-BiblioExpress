package com.biblioexpress.controller;

import com.biblioexpress.dto.*;
import com.biblioexpress.service.BibliotecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BibliotecaController {

    private final BibliotecaService service;

    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }

    @PostMapping("/prestamos/prestar")
    public ResponseEntity<String> prestar(@RequestBody PrestamoRequest request) {
        return ResponseEntity.ok(service.prestar(request));
    }

    @PostMapping("/prestamos/devolver")
    public ResponseEntity<DevolucionResponse> devolver(@RequestBody DevolucionRequest request) {
        return ResponseEntity.ok(service.devolver(request));
    }

    @GetMapping("/materiales/disponibles")
    public ResponseEntity<List<MaterialResponse>> disponibles() {
        return ResponseEntity.ok(service.obtenerDisponibles());
    }

    @PostMapping("/socios/depurar-duplicados")
    public ResponseEntity<List<String>> depurarDuplicados(@RequestBody List<String> dnis) {
        return ResponseEntity.ok(service.depurarDnis(dnis));
    }
}