package com.prog4.ejercicio10.controller;

import com.prog4.ejercicio10.model.Producto;
import com.prog4.ejercicio10.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // POST /api/productos
    // Body: { "nombre": "Mate", "precio": 5000.0, "stock": 100 }
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        Producto guardado = productoRepository.save(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // GET /api/productos
    @GetMapping
    public ResponseEntity<Iterable<Producto>> listar() {
        Iterable<Producto> productos = productoRepository.findAll();
        return ResponseEntity.ok(productos);
    }
}
