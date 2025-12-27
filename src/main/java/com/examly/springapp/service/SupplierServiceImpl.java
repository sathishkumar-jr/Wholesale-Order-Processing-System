package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepo repo;

    public SupplierServiceImpl(SupplierRepo repo) {
        this.repo = repo;
    }

    public Supplier addSupplier(Supplier supplier) {
        return repo.save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return repo.findAll();
    }

    public Supplier getSupplierById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Supplier updateSupplier(int id, Supplier supplier) {
        supplier.setSupplierId(id);
        return repo.save(supplier);
    }
}
