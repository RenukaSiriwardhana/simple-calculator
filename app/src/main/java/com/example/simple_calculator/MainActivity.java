package com.example.simple_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    Button btnAdd, btnSub;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);


        result = findViewById(R.id.result);

        // ADD Button Logic
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String s1 = etNum1.getText().toString();
                String s2 = etNum2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double n1 = Double.parseDouble(s1);
                    double n2 = Double.parseDouble(s2);


                    double calculation = n1 + n2;

                    result.setText("Answer: " + calculation);
                } else {
                    result.setText("Please enter numbers");
                }
            }
        });

        // SUB Button Logic
        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = etNum1.getText().toString();
                String s2 = etNum2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double n1 = Double.parseDouble(s1);
                    double n2 = Double.parseDouble(s2);

                    double calculation = n1 - n2;
                    result.setText("Answer: " + calculation);
                } else {
                    result.setText("Please enter numbers");
                }
            }
        });
    }
}