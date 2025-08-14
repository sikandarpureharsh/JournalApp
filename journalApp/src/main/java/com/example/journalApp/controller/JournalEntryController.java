package com.example.journalApp.controller;

import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return true;
    }


    @GetMapping("id/{Id}")
    public  JournalEntry findById(@PathVariable String Id){
        return journalEntryService.findById(Id).orElse(null);
    }


    @DeleteMapping("id/{Id}")
    public boolean deletejournalid(@PathVariable String Id){
      journalEntryService.deleteByid(Id);
      return true;
    }


    @PutMapping("id/{Id}")
    public JournalEntry updateById(@PathVariable String Id,@RequestBody JournalEntry newEntry){
       JournalEntry oldEntry= journalEntryService.findById(Id).orElse(null);
       if (oldEntry!=null){
           oldEntry.setTitle(newEntry.getTitle()!=null && !newEntry.equals("")? newEntry.getTitle() : oldEntry.getTitle());
           oldEntry.setContent(newEntry.getContent()!=null && !newEntry.equals("")? newEntry.getContent() : oldEntry.getContent());
       }
        journalEntryService.saveEntry(oldEntry);
        return oldEntry;
    }

}
