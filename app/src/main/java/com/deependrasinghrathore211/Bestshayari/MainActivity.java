package com.deependrasinghrathore211.Bestshayari;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputMonthlySalary;
    private AppCompatButton btnCalculatePay, btnCopyResult, btnShareResult, btnReset;
    private CardView resultCardPayWeek;
    private TextView textPayResult;

    private String payResult = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputMonthlySalary = findViewById(R.id.inputMonthlySalary);
        btnCalculatePay = findViewById(R.id.btnCalculatePay);
        btnCopyResult = findViewById(R.id.btnCopyResult);
        btnShareResult = findViewById(R.id.btnShareResult);
        btnReset = findViewById(R.id.btnReset);
        resultCardPayWeek = findViewById(R.id.resultCardPayWeek);
        textPayResult = findViewById(R.id.textPayResult);

        btnCalculatePay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePayBreakdown();
            }
        });

        btnCopyResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShareResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculatePayBreakdown() {
        String monthlyStr = inputMonthlySalary.getText().toString().trim();
        if (TextUtils.isEmpty(monthlyStr)) {
            Toast.makeText(this, "Please enter monthly salary!", Toast.LENGTH_SHORT).show();
            return;
        }
        double monthly;
        try {
            monthly = Double.parseDouble(monthlyStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (monthly < 0) {
            Toast.makeText(this, "Enter a positive value.", Toast.LENGTH_SHORT).show();
            return;
        }
        double weekly = (monthly * 12) / 52.0;
        double daily = monthly / 30.0;
        double hourly = daily / 8.0;

        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.getDefault());
        payResult = "Monthly: " + currency.format(monthly)
                + "\nWeekly: " + currency.format(weekly)
                + "\nDaily: " + currency.format(daily)
                + "\nHourly: " + currency.format(hourly);

        textPayResult.setText(payResult);
        resultCardPayWeek.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (TextUtils.isEmpty(payResult)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PayWeek Result", payResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (TextUtils.isEmpty(payResult)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, payResult + " (via PayWeek!)");
        startActivity(Intent.createChooser(shareIntent, "Share PayWeek Result"));
    }

    private void resetAll() {
        inputMonthlySalary.setText("");
        payResult = "";
        textPayResult.setText("Result will appear here");
        resultCardPayWeek.setVisibility(View.GONE);
    }
}