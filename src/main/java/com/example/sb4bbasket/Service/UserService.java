package com.example.sb4bbasket.Service;

import com.example.sb4bbasket.Entity.User;
import com.example.sb4bbasket.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService
{
    @Autowired
    UserRepository userRepository;

    public User insert(User user) {
        return userRepository.save(user);
    }

    public List<User> insertMany(List<User> user) {
        return userRepository.saveAll(user);
    }

    public List<User> fetch() {
        return userRepository.findAll();
    }

    public User fetchbyid(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public User update(Integer id, User user) {
        User user1=userRepository.findById(id).orElse(null);
        if(user1!=null)
        {
            user1.setUsername(user.getUsername());
            user1.setUseraddress(user.getUseraddress());
            user1.setUserphno(user.getUserphno());
            return userRepository.save(user1);
        }
        return null;
    }

    public String delete(Integer id) {
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
            return "Data deleted successfully";
        }
        return null;
    }
}
