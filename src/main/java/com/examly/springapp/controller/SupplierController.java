package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService service;

    public SupplierController(SupplierService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Supplier> add(@RequestBody Supplier s) {
        return new ResponseEntity<>(service.addSupplier(s), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Supplier>> getAll() {
        return ResponseEntity.ok(service.getAllSuppliers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> get(@PathVariable int id) {
        return ResponseEntity.ok(service.getSupplierById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> update(@PathVariable int id, @RequestBody Supplier s) {
        return ResponseEntity.ok(service.updateSupplier(id, s));
    }
}
