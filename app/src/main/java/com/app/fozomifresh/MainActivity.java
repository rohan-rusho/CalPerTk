package com.app.fozomifresh;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFoodPrice, editTextCalories;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCalPerTkResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFoodPrice = findViewById(R.id.editTextFoodPrice);
        editTextCalories = findViewById(R.id.editTextCalories);
        btnCalc = findViewById(R.id.btnCalculateCalPerTk);
        btnCopy = findViewById(R.id.btnCopyCalPerTk);
        btnShare = findViewById(R.id.btnShareCalPerTk);
        btnReset = findViewById(R.id.btnResetCalPerTk);
        resultCard = findViewById(R.id.resultCardCalPerTk);
        textCalPerTkResult = findViewById(R.id.textCalPerTkResult);

        resultCard.setVisibility(View.VISIBLE);
        textCalPerTkResult.setText("Calories per taka will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCalPerTk();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateCalPerTk() {
        String priceStr = editTextFoodPrice.getText().toString().trim();
        String caloriesStr = editTextCalories.getText().toString().trim();

        if (priceStr.isEmpty() || caloriesStr.isEmpty()) {
            Toast.makeText(this, "Enter both food price and calories.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double price = Double.parseDouble(priceStr);
            double calories = Double.parseDouble(caloriesStr);

            if (price <= 0 || calories < 0) {
                Toast.makeText(this, "Price must be positive; calories not negative.", Toast.LENGTH_SHORT).show();
                return;
            }

            double calPerTk = calories / price;
            resultText = "Calories per taka: " + format.format(calPerTk);
            textCalPerTkResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CalPerTk Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextFoodPrice.setText("");
        editTextCalories.setText("");
        resultText = "";
        textCalPerTkResult.setText("Calories per taka will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}