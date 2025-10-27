package com.examly.springapp.controller;

import com.examly.springapp.model.BudgetEntry;
import com.examly.springapp.service.BudgetEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget")
@CrossOrigin(origins = "*")
public class BudgetEntryController {

  @Autowired
  private BudgetEntryService service;

  
  @PostMapping
  public ResponseEntity<BudgetEntry> addEntry(@RequestBody BudgetEntry entry) {
    BudgetEntry savedEntry = service.addEntry(entry);
    return ResponseEntity.ok(savedEntry);
  }

  
  @GetMapping
  public ResponseEntity<List<BudgetEntry>> getAllEntries() {
    List<BudgetEntry> entries = service.getAllEntries();
    return ResponseEntity.ok(entries);
  }

  
  @GetMapping("/{id}")
  public ResponseEntity<BudgetEntry> getEntryById(@PathVariable Long id) {
    BudgetEntry entry = service.getEntryById(id);
    if (entry != null) {
      return ResponseEntity.ok(entry);
    }
    return ResponseEntity.notFound().build();
  }

  
  @GetMapping("/category/{category}")
  public ResponseEntity<List<BudgetEntry>> getEntriesByCategory(@PathVariable String category) {
    List<BudgetEntry> entries = service.getEntriesByCategory(category);
    return ResponseEntity.ok(entries);
  }

  
  @PutMapping("/{id}")
  public ResponseEntity<BudgetEntry> updateEntry(@PathVariable Long id, @RequestBody BudgetEntry entry) {
    BudgetEntry updatedEntry = service.updateEntry(id, entry);
    if (updatedEntry != null) {
      return ResponseEntity.ok(updatedEntry);
    }
    return ResponseEntity.notFound().build();
  }

  
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteEntry(@PathVariable Long id) {
    String message = service.deleteEntry(id);
    if (message.startsWith("Entry deleted")) {
      return ResponseEntity.ok(message);
    }
    return ResponseEntity.notFound().build();
  }
}