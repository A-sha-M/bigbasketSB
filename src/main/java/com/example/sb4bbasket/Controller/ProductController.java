package com.example.sb4bbasket.Controller;

import com.example.sb4bbasket.Entity.Product;
import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;
    @PostMapping("/insert")
    public Product insert(@RequestBody Product product)
    {
        return productService.insert(product);
    }

    @PostMapping("/insertMany")
    public List<Product> insertMany(@RequestBody List<Product> product)
    {
        return productService.insertMany(product);
    }

    @GetMapping("/fetch")
    public List<Product> fetch()
    {
        return productService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public Product fetchbyid(@PathVariable Integer id)
    {
        return productService.fetchbyid(id);
    }

    @PutMapping("/update/{id}")
    public Product update(@PathVariable Integer id,@RequestBody Product product)
    {
        return productService.update(id,product);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return productService.delete(id);
    }
}
