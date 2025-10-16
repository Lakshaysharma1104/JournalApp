package com.example.myFirstProject.service;

import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


//import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class UserServiceTests {
     @Autowired
    private  UserRepository userRepository;

    @Test
    public void testFindByUsername() {
        User shiv = userRepository.findByUserName("shiv");
        assertNotNull(shiv);
    }

//    @Test
//    public void testdeleteById() {
//
//        User shiv = userRepository.findById();
//        assertNotNull(shiv);
//    }

}
