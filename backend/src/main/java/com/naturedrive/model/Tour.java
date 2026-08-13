package com.naturedrive.model;

import jakarta.persistence.*;

// @Entity tells Spring/JPA: "this class = a database table"
// By default the table is named "tour"
@Entity
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment id
    private Long id;

    private String name;         // e.g. "Kashmir Valley Trek"
    private String location;     // e.g. "Kashmir"
    private String category;     // Safari / Beach / Mountain - matches your homepage tags
    private double price;
    private String imageUrl;
    private String description;

    // JPA REQUIRES a no-arg constructor - it uses this internally when reading from DB
    public Tour() {
    }

    public Tour(String name, String location, String category, double price, String imageUrl, String description) {
        this.name = name;
        this.location = location;
        this.category = category;
        this.price = price;
        this.imageUrl = imageUrl;
        this.description = description;
    }

    // Getters and setters - Spring uses these to convert this object to/from JSON automatically.
    // You never call these yourself when handling web requests; Spring does it behind the scenes.
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
