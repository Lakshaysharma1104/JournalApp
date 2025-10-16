package com.example.myFirstProject.service;

import com.example.myFirstProject.Entity.JournalEntry;
import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.repository.JournalEntryRepository;
import com.example.myFirstProject.service.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
//@NoArgsConstructor
public class JournalEntryService {

    private final JournalEntryRepository journalEntryRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(JournalEntryService.class);

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName){

        try {
            User user = userService.findByUserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveEntry(user);
        }catch (Exception e) {
          logger.error(e.getMessage());
        }

    }
    public void saveEntry(JournalEntry journalEntry){
        try {

            journalEntryRepository.save(journalEntry);
        }catch (Exception e) {
           log.error("Exception is"+e.getMessage());
        }

    }

    public List<JournalEntry> getAll(){
      return  journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getJournalEntryById(ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String userName) {
        boolean removed = false;
       try{
           User user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(journalId -> journalId.getId().equals(id));
           if(removed){
               userService.saveEntry(user);
               journalEntryRepository.deleteById(id);
           }

       }catch (Exception e) {
           log.error("Exception is"+e);
       }
        return removed;
    }


}
