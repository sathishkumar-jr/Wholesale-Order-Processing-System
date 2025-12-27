package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService service;

    public CustomerReturnController(CustomerReturnService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerReturn> add(@RequestBody CustomerReturn c) {
        return new ResponseEntity<>(service.addReturn(c), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAll() {
        return ResponseEntity.ok(service.getAllReturns());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> get(@PathVariable int id) {
        return ResponseEntity.ok(service.getReturnById(id));
    }
}
