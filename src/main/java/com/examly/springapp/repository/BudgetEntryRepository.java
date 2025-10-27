package com.examly.springapp.repository;

import com.examly.springapp.model.BudgetEntry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BudgetEntryRepository extends JpaRepository<BudgetEntry, Long> {
  List<BudgetEntry> findByCategory(String category);
}