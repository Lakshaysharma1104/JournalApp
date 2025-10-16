package com.example.myFirstProject.Controller;


import com.example.myFirstProject.Entity.JournalEntry;
import com.example.myFirstProject.Entity.User;
import com.example.myFirstProject.service.JournalEntryService;
import com.example.myFirstProject.service.UserService;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Journal")
@AllArgsConstructor
public class JournalEntryController {

      private final JournalEntryService journalEntryService;
      private final UserService  userService;


         @GetMapping
         public ResponseEntity<?> getAllJournalEntriesOfUser(){
             Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
             String userName = authentication.getName();
             User user = userService.findByUserName(userName);
             List<JournalEntry> all = user.getJournalEntries();
             if(!all.isEmpty() && all != null){
                 return ResponseEntity.ok(all);
             }
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }

         @GetMapping("id/{id}")
         public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId id){
             Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
             String userName = authentication.getName();
             User user = userService.findByUserName(userName);
             List<JournalEntry> list = user.getJournalEntries().stream().filter(x -> x.getId()
                             .equals(id))
                     .toList();

             if(!list.isEmpty()){
                 Optional<JournalEntry>  journalEntryById = journalEntryService.getJournalEntryById(id);
                 return journalEntryById
                         .map(journalEntry -> new ResponseEntity<>(journalEntry, HttpStatus.OK))
                         .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
             }


           return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         @PostMapping
         public ResponseEntity<JournalEntry> create(@RequestBody JournalEntry journalEntry){
             try {
//                 journalEntry.setDate(LocalDateTime.now());
                 Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                 String userName = authentication.getName();
                 journalEntryService.saveEntry(journalEntry,userName);
                 return new ResponseEntity<>(journalEntry,HttpStatus.CREATED);
             }catch(Exception e) {
                 return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
             }


         }


         @DeleteMapping("delete/{id}")
         public ResponseEntity<?> deleteEntry(@PathVariable ObjectId id){
             Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
             String userName = authentication.getName();
             boolean removed = journalEntryService.deleteById(id, userName);

             return removed ?new ResponseEntity<>(HttpStatus.NO_CONTENT):new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }

         @PutMapping("update/{id}")
    public ResponseEntity<?> updateEntry(@PathVariable ObjectId id,
                                         @RequestBody JournalEntry newEntry){
             Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
             String userName = authentication.getName();
             User user = userService.findByUserName(userName);
             List<JournalEntry> list = user.getJournalEntries().stream().filter(x -> x.getId()
                             .equals(id)).toList();

             if(!list.isEmpty()){
                 Optional<JournalEntry>  journalEntryById = journalEntryService.getJournalEntryById(id);
                 if(journalEntryById.isPresent()){
                     JournalEntry old = journalEntryById.get();
                     old.setTitle(newEntry.getTitle()!= null && !newEntry.getTitle().equals("")? newEntry.getTitle() :  old.getTitle());
                     old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("")?newEntry.getContent():old.getContent());
                     journalEntryService.saveEntry(old);
                     return new ResponseEntity<>(old,HttpStatus.OK) ;
                 }
             }



             return new ResponseEntity<>(HttpStatus.NOT_FOUND) ;
         }

}
