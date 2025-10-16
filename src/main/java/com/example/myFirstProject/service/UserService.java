package com.example.myFirstProject.service;

import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
//@NoArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void saveEntry(User user){
        try{
            userRepository.save(user);
        }catch (Exception e) {
            log.warn("Error while saving user [{}]: {}", user.getUserName(), e.getMessage(), e);
        }
    }

    public void saveNewUser(User user){
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
        } catch (Exception e) {
            log.debug("This is a debug message");
            log.info("This is an info message");
            log.warn("This is a warn message");
            log.error("This is an error message");
            log.warn("Error while saving user [{}]: {}", user.getUserName(), e.getMessage(), e);
                             
        }

    }
    public List<User> getAll(){
      return  userRepository.findAll();
    }

    public Optional<User> getJournalEntryById(ObjectId id) {
        return userRepository.findById(id);
    }
    public void deleteById(ObjectId id) {
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }
    public void saveAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(user);

    }
}
