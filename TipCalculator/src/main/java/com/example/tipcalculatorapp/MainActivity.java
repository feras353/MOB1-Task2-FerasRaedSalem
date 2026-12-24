package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText costEditText;
    private RadioGroup tipOptionsGroup;
    private SwitchMaterial roundUpSwitch;
    private TextView tipResultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        costEditText = findViewById(R.id.costOfServiceEditText);
        tipOptionsGroup = findViewById(R.id.tipOptionsRadioGroup);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);
        Button calculateButton = findViewById(R.id.calculateButton);
        tipResultTextView = findViewById(R.id.tipResultTextView);

        displayTip(0.0);

        calculateButton.setOnClickListener(v -> calculateTip());
    }

    private void calculateTip() {
        String costText = costEditText.getText() != null
                ? costEditText.getText().toString().trim()
                : "";

        if (TextUtils.isEmpty(costText)) {
            displayTip(0.0);
            return;
        }

        double cost = Double.parseDouble(costText);

        int selectedId = tipOptionsGroup.getCheckedRadioButtonId();
        double tipPercentage;
        if (selectedId == R.id.optionTwentyPercent) {
            tipPercentage = 0.20;
        } else if (selectedId == R.id.optionEighteenPercent) {
            tipPercentage = 0.18;
        } else {
            tipPercentage = 0.15;
        }

        double tip = cost * tipPercentage;
        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        displayTip(tip);
    }

    private void displayTip(double tip) {
        String formattedTip = NumberFormat.getCurrencyInstance().format(tip);
        tipResultTextView.setText(getString(R.string.tip_amount, formattedTip));
    }
}