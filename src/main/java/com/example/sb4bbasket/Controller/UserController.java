package com.example.sb4bbasket.Controller;

import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Service.UserService;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Autowired
    UserService userService;
    @PostMapping("/insert")
    public User insert(@RequestBody User user)
    {
        return userService.insert(user);
    }

    @PostMapping("/insertMany")
    public List<User> insertAll(@RequestBody List<User> user)
    {
        return userService.insertMany(user);
    }

    @GetMapping("/fetch")
    public List<User> fetch(User user)
    {
        return userService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public User fetchbyid(@PathVariable Integer id)
    {
        return userService.fetchbyid(id);
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable Integer id,@RequestBody User user)
    {
        return userService.update(id,user);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return userService.delete(id);
    }
}
