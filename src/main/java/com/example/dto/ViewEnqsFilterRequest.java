package com.example.dto;

public class ViewEnqsFilterRequest {
    private String courseName;
    private String classMode;
    private String engStatus;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getClassMode() {
        return classMode;
    }

    public void setClassMode(String classMode) {
        this.classMode = classMode;
    }

    public String getEngStatus() {
        return engStatus;
    }

    public void setEngStatus(String engStatus) {
        this.engStatus = engStatus;
    }
}
