package com.examly.springapp.model;

import javax.persistence.*;

@Entity
@Table(name = "budget_entries")
public class BudgetEntry {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;

  private Double amount;

  private String category;

  private String description = "";

  private String date;

  // Default constructor
  public BudgetEntry() {}

  // Parameterized constructor
  public BudgetEntry(String title, Double amount, String category, String description, String date) {
    this.title = title;
    this.amount = amount;
    this.category = category;
    this.description = description;
    this.date = date;
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getDate() {
    return date;
  }

  public void setDate(String date) {
    this.date = date;
  }
}