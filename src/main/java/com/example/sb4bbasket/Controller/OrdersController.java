package com.example.sb4bbasket.Controller;

import com.example.sb4bbasket.Entity.Orders;
import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Service.OrderService;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrdersController {
    @Autowired
    OrderService orderService;

    @PostMapping("/insert")
    public Orders insert(@RequestBody Orders orders)
    {
        return orderService.insert(orders);
    }

    @PostMapping("/insertMany")
    public List<Orders> insertAll(@RequestBody List<Orders> orders)
    {
        return orderService.insertMany(orders);
    }

    @GetMapping("/fetch")
    public List<Orders> fetch( )
    {
        return orderService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public Orders fetchbyid(@PathVariable Integer id)
    {
        return orderService.fetchbyid(id);
    }


    /*@PutMapping("/update/{id}")
    public Orders update(@PathVariable Integer id,@RequestBody Orders orders)
    {
        return orderService.update(id,orders);
    }
    */

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return orderService.delete(id);
    }
}
