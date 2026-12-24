package com.example.courseslistapp;

public class Topic {
    private final int titleResourceId;
    private final int availableCourses;
    private final int imageResourceId;

    public Topic(int titleResourceId, int availableCourses, int imageResourceId) {
        this.titleResourceId = titleResourceId;
        this.availableCourses = availableCourses;
        this.imageResourceId = imageResourceId;
    }

    public int getTitleResourceId() {
        return titleResourceId;
    }

    public int getAvailableCourses() {
        return availableCourses;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}