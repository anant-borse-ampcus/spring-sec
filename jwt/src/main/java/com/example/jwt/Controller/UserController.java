package com.example.jwt.Controller;

import com.example.jwt.Model.Users;
import com.example.jwt.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    UserService userService;

    //http://localhost:8081/api/users

    @GetMapping("/users")
    public List<Users> getUser() {
        return  this.userService.getUsers();
    }
}
