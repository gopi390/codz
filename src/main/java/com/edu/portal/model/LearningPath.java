package com.edu.portal.model;

import jakarta.persistence.*;

@Entity
public class LearningPath {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 500)
    private String description;
    private int totalModules;

    public LearningPath() {}
    public LearningPath(String title, String description, int totalModules) {
        this.title = title;
        this.description = description;
        this.totalModules = totalModules;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getTotalModules() { return totalModules; }
    public void setTotalModules(int totalModules) { this.totalModules = totalModules; }
}
