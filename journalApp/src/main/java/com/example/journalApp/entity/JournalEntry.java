package com.example.journalApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.lang.annotation.Documented;
import java.time.LocalDateTime;
import java.util.Date;

//it is known as POJO class
@Entity
@Table
@Data
public class JournalEntry {
    @Id
     private String id;
     private String title;
     private String content;
     private LocalDateTime date;


}
