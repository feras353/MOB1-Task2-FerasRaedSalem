package com.example.affirmationsapp;

import java.util.Arrays;
import java.util.List;

public class Datasource {

    public List<Affirmation> loadAffirmations() {
        return Arrays.asList(
                new Affirmation(R.string.affirmation1, R.drawable.image1),
                new Affirmation(R.string.affirmation2, R.drawable.image2),
                new Affirmation(R.string.affirmation3, R.drawable.image3),
                new Affirmation(R.string.affirmation4, R.drawable.image4),
                new Affirmation(R.string.affirmation5, R.drawable.image5),
                new Affirmation(R.string.affirmation6, R.drawable.image6)
        );
    }
}