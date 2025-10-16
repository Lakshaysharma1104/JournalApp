package com.example.myFirstProject.Controller;

import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Public")
@AllArgsConstructor
public class PublicController {

    private final UserService userService;

    @GetMapping("/health-check")
    public  String healthCheck() {
        return "ok";
    }


    @PostMapping("/createUser")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }
}
