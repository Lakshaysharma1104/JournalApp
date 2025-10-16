package com.example.myFirstProject.service;

import com.example.myFirstProject.service.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.core.userdetails.User;
import com.example.myFirstProject.Entity.User;
//import org.springframework.security.core.userdetails.User;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.ArrayList;

import static org.mockito.Mockito.when;

public class UserDetailsServiceImplTests {

    @InjectMocks
    private UserDetailServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
        void setUp(){
            MockitoAnnotations.initMocks(this);
        }

    @Test
    void loadUserByUsername(){
        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("shiv").password("shiv").roles(new ArrayList<>()).build());
        UserDetails user = userDetailsService.loadUserByUsername("shiv");
    }
}
