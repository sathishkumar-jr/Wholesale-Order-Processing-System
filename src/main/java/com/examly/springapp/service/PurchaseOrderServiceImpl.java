package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo repo;

    public PurchaseOrderServiceImpl(PurchaseOrderRepo repo) {
        this.repo = repo;
    }

    public PurchaseOrder addPurchaseOrder(PurchaseOrder order) {
        return repo.save(order);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }

    public PurchaseOrder getPurchaseOrderById(int id) {
        return repo.findById(id).orElse(null);
    }

    public PurchaseOrder updatePurchaseOrder(int id, PurchaseOrder order) {
        order.setPurchaseOrderId(id);
        return repo.save(order);
    }
}
