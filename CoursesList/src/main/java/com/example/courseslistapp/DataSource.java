package com.example.courseslistapp;

import java.util.Arrays;
import java.util.List;

public class DataSource {

    public List<Topic> loadTopics() {
        return Arrays.asList(
                new Topic(R.string.course_architecture, 58, R.drawable.architecture),
                new Topic(R.string.course_crafts, 121, R.drawable.crafts),
                new Topic(R.string.course_design, 78, R.drawable.design),
                new Topic(R.string.course_culinary, 118, R.drawable.culinary),
                new Topic(R.string.course_fashion, 92, R.drawable.fashion),
                new Topic(R.string.course_film, 165, R.drawable.film),
                new Topic(R.string.course_gaming, 164, R.drawable.gaming),
                new Topic(R.string.course_drawing, 326, R.drawable.drawing),
                new Topic(R.string.course_lifestyle, 305, R.drawable.lifestyle),
                new Topic(R.string.course_music, 212, R.drawable.music),
                new Topic(R.string.course_painting, 172, R.drawable.painting),
                new Topic(R.string.course_photography, 321, R.drawable.photography),
                new Topic(R.string.course_physics, 229, R.drawable.physics),
                new Topic(R.string.course_tech, 118, R.drawable.tech)
        );
    }
}
