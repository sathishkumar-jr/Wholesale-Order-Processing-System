package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    private final CustomerReturnRepo repo;

    public CustomerReturnServiceImpl(CustomerReturnRepo repo) {
        this.repo = repo;
    }

    public CustomerReturn addReturn(CustomerReturn customerReturn) {
        return repo.save(customerReturn);
    }

    public List<CustomerReturn> getAllReturns() {
        return repo.findAll();
    }

    public CustomerReturn getReturnById(int id) {
        return repo.findById(id).orElse(null);
    }
}
