package com.naturedrive.model;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tourId;         // which tour was booked
    private String customerName;
    private String customerEmail;
    private int numberOfPeople;
    private double totalPrice;
    private String status;       // "PENDING", "PAID", "CONFIRMED" - mirrors your diagram's flow

    public Booking() {
    }

    public Booking(Long tourId, String customerName, String customerEmail, int numberOfPeople, double totalPrice) {
        this.tourId = tourId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.numberOfPeople = numberOfPeople;
        this.totalPrice = totalPrice;
        this.status = "PENDING";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTourId() { return tourId; }
    public void setTourId(Long tourId) { this.tourId = tourId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getNumberOfPeople() { return numberOfPeople; }
    public void setNumberOfPeople(int numberOfPeople) { this.numberOfPeople = numberOfPeople; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
