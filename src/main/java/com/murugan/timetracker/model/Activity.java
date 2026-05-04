package com.murugan.timetracker.model;

import jakarta.persistence.*;

@Entity   // 🔥 MUST
public class Activity {

    @Id   // 🔥 Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int hours;
    private String category;

    public Activity() {}

    public Activity(String name, int hours, String category) {
        this.name = name;
        this.hours = hours;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHours() {
        return hours;
    }

    public String getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}