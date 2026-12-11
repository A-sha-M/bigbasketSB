package com.example.sb4bbasket.Service;

import com.example.sb4bbasket.Entity.Orders;
import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Repository.OrderRepository;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    public Orders insert(Orders orders) {
        return orderRepository.save(orders);
    }


    public List<Orders> insertMany(List<Orders> orders) {
        return orderRepository.saveAll(orders);
    }

    public List<Orders> fetch() {
        return orderRepository.findAll();
    }

    public Orders fetchbyid(Integer id) {
        return orderRepository.findById(id).orElse(null);
    }

    /*public Orders update(Integer id, Orders orders) {
        Order order1=orderRepository.findById(id).orElse(null);
        if(order1!=null)
        {
            order1.setUsername(orders.get);
            order1.setUseraddress(orders.getUseraddress());
            order1.setUserphno(orders.getUserphno());
            return orderRepository.save(order1);
        }
        return null;
    }*/

    public String delete(Integer id) {
        if(orderRepository.existsById(id)){
            orderRepository.deleteById(id);
            return "Data deleted successfully";
        }
        return null;
    }

}
