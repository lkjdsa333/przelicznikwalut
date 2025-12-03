package com.example.przelicznikwalut;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private Spinner fromCurrencySpinner;
    private Spinner toCurrencySpinner;
    private EditText amountInput;
    private TextView resultText;
    private Button convertButton;

    private final String[] currencies = {"PLN", "EUR", "USD", "GBP"};

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fromCurrencySpinner = findViewById(R.id.fromCurrencySpinner);
        toCurrencySpinner = findViewById(R.id.toCurrencySpinner);
        amountInput = findViewById(R.id.amountInput);
        resultText = findViewById(R.id.resultText);
        convertButton = findViewById(R.id.convertButton);

        prefs = getSharedPreferences("settings", MODE_PRIVATE);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                currencies
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        fromCurrencySpinner.setAdapter(adapter);
        toCurrencySpinner.setAdapter(adapter);

        int savedFrom = prefs.getInt("from", 0);
        int savedTo = prefs.getInt("to", 0);

        fromCurrencySpinner.setSelection(savedFrom);
        toCurrencySpinner.setSelection(savedTo);

        convertButton.setOnClickListener(v -> convertCurrency());
    }

    private void convertCurrency() {

        String amountStr = amountInput.getText().toString();

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Wprowadź kwotę", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);

        String fromCurrency = fromCurrencySpinner.getSelectedItem().toString();
        String toCurrency = toCurrencySpinner.getSelectedItem().toString();

        double result = 0.0;

        double EUR = 4.30;
        double USD = 4.00;
        double GBP = 5.00;

        double amountInPln = 0;

        switch (fromCurrency) {
            case "PLN":
                amountInPln = amount;
                break;
            case "EUR":
                amountInPln = amount * EUR;
                break;
            case "USD":
                amountInPln = amount * USD;
                break;
            case "GBP":
                amountInPln = amount * GBP;
                break;
        }

        switch (toCurrency) {
            case "PLN":
                result = amountInPln;
                break;
            case "EUR":
                result = amountInPln / EUR;
                break;
            case "USD":
                result = amountInPln / USD;
                break;
            case "GBP":
                result = amountInPln / GBP;
                break;
        }

        resultText.setText(String.format("%.2f %s", result, toCurrency));

        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("from", fromCurrencySpinner.getSelectedItemPosition());
        editor.putInt("to", toCurrencySpinner.getSelectedItemPosition());
        editor.apply();
    }
}