package com.bezkoder.spring.redis.model;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tutorials")
@NoArgsConstructor
@Getter
@Setter
public class Tutorial implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private long id;

  @Column(name = "title")
  private String title;

  @Column(name = "description")
  private String description;

  @Column(name = "published")
  private boolean published;

  @Column(name = "stock")
  private Integer stock;

  public Tutorial(String title, String description, boolean published, Integer stock) {
    this.title = title;
    this.description = description;
    this.published = published;
    this.stock = stock;
  }

}
