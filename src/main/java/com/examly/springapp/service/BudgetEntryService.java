package com.examly.springapp.service;

import com.examly.springapp.model.BudgetEntry;
import java.util.List;

public interface BudgetEntryService {

  // Add a new budget entry
  BudgetEntry addEntry(BudgetEntry entry);

  // Retrieve all budget entries
  List<BudgetEntry> getAllEntries();

  // Retrieve a budget entry by ID
  BudgetEntry getEntryById(Long id);

  // Retrieve budget entries by category
  List<BudgetEntry> getEntriesByCategory(String category);

  // Update an existing budget entry by ID
  BudgetEntry updateEntry(Long id, BudgetEntry entry);

  // Delete a budget entry by ID
  String deleteEntry(Long id);
}