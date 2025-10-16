package com.example.myFirstProject.service.repository;

import com.example.myFirstProject.Entity.JournalEntry;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {



}
