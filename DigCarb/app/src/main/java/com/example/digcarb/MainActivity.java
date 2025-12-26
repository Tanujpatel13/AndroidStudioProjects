package com.example.digcarb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnManual = findViewById(R.id.btnManual);
        Button btnAuto = findViewById(R.id.btnAuto);

        btnManual.setOnClickListener(v ->
                startActivity(new Intent(this, ManualActivity.class)));

        btnAuto.setOnClickListener(v ->
                startActivity(new Intent(this, AutoActivity.class)));
    }
}
