package com.tnsif.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public List<Order> listAll() {
        return repo.findAll();
    }

    public Order get(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Order save(Order order) {
        return repo.save(order);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}