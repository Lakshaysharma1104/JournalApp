package com.example.myFirstProject.Controller;


import com.example.myFirstProject.Entity.JournalEntry;
import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.JournalEntryService;
import com.example.myFirstProject.service.UserService;
import com.example.myFirstProject.service.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {

   private final UserService userService;
   private final UserRepository userRepository;



   @PutMapping("/updateUser")
    public ResponseEntity<?> updateUser(@RequestBody User user){
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      String userName = authentication.getName();
       User userInDb = userService.findByUserName(userName);
           userInDb.setUserName(user.getUserName());
           userInDb.setPassword(user.getPassword());
       userService.saveNewUser(userInDb);

   return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }

   @DeleteMapping("delete")
    public ResponseEntity<?> deleteUser(@RequestBody User user){
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
       String userName = authentication.getName();
       userRepository.deleteByUserName(user);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }

}
