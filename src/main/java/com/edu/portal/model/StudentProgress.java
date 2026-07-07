package com.edu.portal.model;

import jakarta.persistence.*;

@Entity
public class StudentProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    
    @ManyToOne
    private LearningPath learningPath;
    
    private int modulesCompleted;
    private String currentStatus;

    public int getPercentComplete() {
        if (learningPath == null || learningPath.getTotalModules() == 0) return 0;
        return (int) Math.round(((double) modulesCompleted / learningPath.getTotalModules()) * 100);
    }

    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public LearningPath getLearningPath() { return learningPath; }
    public void setLearningPath(LearningPath learningPath) { this.learningPath = learningPath; }
    public int getModulesCompleted() { return modulesCompleted; }
    public void setModulesCompleted(int modulesCompleted) { this.modulesCompleted = modulesCompleted; }
    public String getCurrentStatus() { return currentStatus; }
    public void setCurrentStatus(String currentStatus) { this.currentStatus = currentStatus; }
}
