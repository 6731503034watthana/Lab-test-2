package com.example.restaurant_menu.menu;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class MenuItem {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String category;
  private BigDecimal price;
  private Boolean available = true;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getCategory() { return category; }
  public void setCategory(String category) { this.category = category; }
  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }
  public Boolean getAvailable() { return available; }
  public void setAvailable(Boolean available) { this.available = available; }
}
