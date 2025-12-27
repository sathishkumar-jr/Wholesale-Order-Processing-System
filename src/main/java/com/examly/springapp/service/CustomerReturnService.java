package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.CustomerReturn;

public interface CustomerReturnService {
    CustomerReturn addReturn(CustomerReturn customerReturn);
    List<CustomerReturn> getAllReturns();
    CustomerReturn getReturnById(int id);
}
