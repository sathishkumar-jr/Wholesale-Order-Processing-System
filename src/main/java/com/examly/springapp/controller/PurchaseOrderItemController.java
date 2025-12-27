package com.examly.springapp.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    private final PurchaseOrderItemService service;

    public PurchaseOrderItemController(PurchaseOrderItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> add(@RequestBody PurchaseOrderItem item) {
        return new ResponseEntity<>(service.addItem(item), HttpStatus.CREATED);
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getByOrder(@PathVariable int id) {
        return ResponseEntity.ok(service.getItemsByOrderId(id));
    }
}
