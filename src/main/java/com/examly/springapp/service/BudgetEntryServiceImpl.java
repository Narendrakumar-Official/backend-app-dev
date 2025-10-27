package com.examly.springapp.service;

import com.examly.springapp.model.BudgetEntry;
import com.examly.springapp.repository.BudgetEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BudgetEntryServiceImpl implements BudgetEntryService {

  @Autowired
  private BudgetEntryRepository repository;

  @Override
  public BudgetEntry addEntry(BudgetEntry entry) {
    if(entry.getDescription() == null) entry.setDescription("");
    return repository.save(entry);
  }

  @Override
  public List<BudgetEntry> getAllEntries() {
    return repository.findAll();
  }

  @Override
  public BudgetEntry getEntryById(Long id) {
    Optional<BudgetEntry> entry = repository.findById(id);
    return entry.orElse(null); // returns null if not found
  }

  @Override
  public List<BudgetEntry> getEntriesByCategory(String category) {
    return repository.findByCategory(category);
  }

  @Override
  public BudgetEntry updateEntry(Long id, BudgetEntry entry) {
    Optional<BudgetEntry> existingOpt = repository.findById(id);
    if(existingOpt.isPresent()) {
      BudgetEntry existing = existingOpt.get();
      existing.setTitle(entry.getTitle());
      existing.setAmount(entry.getAmount());
      existing.setCategory(entry.getCategory());
      existing.setDescription(entry.getDescription() != null ? entry.getDescription() : "");
      existing.setDate(entry.getDate());
      return repository.save(existing);
    }
    return null;
  }

  @Override
  public String deleteEntry(Long id) {
    Optional<BudgetEntry> existingOpt = repository.findById(id);
    if(existingOpt.isPresent()) {
      repository.deleteById(id);
      return "Entry deleted successfully: " + id;
    }
    return "Entry not found: " + id;
  }
}