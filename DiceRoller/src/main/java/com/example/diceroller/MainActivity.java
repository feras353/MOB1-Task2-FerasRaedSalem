package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImageView;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImageView = findViewById(R.id.diceImageView);
        Button rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
        rollDice();
    }

    private void rollDice() {
        int diceRoll = random.nextInt(6) + 1;

        int drawableRes;
        switch (diceRoll) {
            case 1:
                drawableRes = R.drawable.dice_1;
                break;
            case 2:
                drawableRes = R.drawable.dice_2;
                break;
            case 3:
                drawableRes = R.drawable.dice_3;
                break;
            case 4:
                drawableRes = R.drawable.dice_4;
                break;
            case 5:
                drawableRes = R.drawable.dice_5;
                break;
            default:
                drawableRes = R.drawable.dice_6;
                break;
        }

        diceImageView.setImageResource(drawableRes);
        diceImageView.setContentDescription(getString(R.string.dice_rolled_desc, diceRoll));
    }
}