package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int state = 1;
    private int squeezeCount = 0;
    private final Random random = new Random();

    private TextView lemonTextView;
    private ImageView lemonImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonTextView = findViewById(R.id.lemonTextView);
        lemonImageView = findViewById(R.id.lemonImageView);

        updateUi();

        lemonImageView.setOnClickListener(v -> handleTap());
    }

    private void handleTap() {
        if (state == 1) {
            state = 2;
            squeezeCount = random.nextInt(4) + 2;
        } else if (state == 2) {
            squeezeCount--;
            if (squeezeCount <= 0) {
                state = 3;
            }
        } else if (state == 3) {
            state = 4;
        } else {
            state = 1;
        }
        updateUi();
    }

    private void updateUi() {
        if (state == 1) {
            lemonTextView.setText(R.string.lemon_select);
            lemonImageView.setContentDescription(getString(R.string.lemon_select));
            lemonImageView.setImageResource(R.drawable.lemon_tree);
        } else if (state == 2) {
            lemonTextView.setText(R.string.lemon_squeeze);
            lemonImageView.setContentDescription(getString(R.string.lemon_squeeze));
            lemonImageView.setImageResource(R.drawable.lemon_squeeze);
        } else if (state == 3) {
            lemonTextView.setText(R.string.lemon_drink);
            lemonImageView.setContentDescription(getString(R.string.lemon_drink));
            lemonImageView.setImageResource(R.drawable.lemon_drink);
        } else {
            lemonTextView.setText(R.string.lemon_empty_glass);
            lemonImageView.setContentDescription(getString(R.string.lemon_empty_glass));
            lemonImageView.setImageResource(R.drawable.lemon_restart);
        }
    }
}