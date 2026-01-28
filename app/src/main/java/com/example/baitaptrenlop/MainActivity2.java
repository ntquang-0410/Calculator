package com.example.baitaptrenlop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtResult = findViewById(R.id.txtResult);
        Button btnNext2 = findViewById(R.id.btnNext2);

        // Nhận dữ liệu từ MainActivity
        Intent intent = getIntent();
        if (intent != null) {
            String a = intent.getStringExtra("valueA");
            String b = intent.getStringExtra("valueB");
            txtResult.setText("Biến a: " + a + "\nBiến b: " + b);
        }

        btnNext2.setOnClickListener(v -> {
            Intent nextIntent = new Intent(MainActivity2.this, MainActivity3.class);
            startActivity(nextIntent);
        });
    }
}