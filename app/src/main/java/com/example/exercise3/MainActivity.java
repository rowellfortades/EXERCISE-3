package com.example.exercise3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    AutoCompleteTextView autoCompleteCountry;
    Button btnShow;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etName = findViewById(R.id.etName);
        autoCompleteCountry = findViewById(R.id.autoCompleteCountry);
        btnShow = findViewById(R.id.btnShow);
        tvResult = findViewById(R.id.tvResult);


        String[] countries = {
                "Philippines", "United States", "Canada", "Japan",
                "China", "Australia", "India", "United Kingdom",
                "France", "Germany", "South Korea"
        };


        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                countries
        );
        autoCompleteCountry.setAdapter(adapter);


        btnShow.setOnClickListener(view -> {
            String name = etName.getText().toString();
            String country = autoCompleteCountry.getText().toString();

            if (name.isEmpty() || country.isEmpty()) {
                tvResult.setText("Please fill in both fields.");
            } else {
                tvResult.setText("Name: " + name + "\nCountry: " + country);
            }
        });
    }
}