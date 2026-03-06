package com.makers.makersbnb.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

// @Entity - instances of this class map to database records
@Entity
// @Table - those records can be found in the spaces table
@Table(name = "SPACES")
public class Space {

    // the following field (id) is the primary key for this Entity
    @Id
    // the value of id is generated automatically
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // a second field that holds the name of each space
    private String name;
    private String description;
    private BigDecimal price;

    // a zero-arguments constructor
    public Space() {}

    // a one-argument constructor
    public Space(String name, String description, BigDecimal price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    //getters & setters for each field
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return this.description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() {return this.price;}
    public void setPrice(BigDecimal price) {this.price = price;}

}
