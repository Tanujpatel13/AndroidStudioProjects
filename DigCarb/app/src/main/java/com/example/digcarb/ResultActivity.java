package com.example.digcarb;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        double total = getIntent().getDoubleExtra("total", 0);

        TextView tv = findViewById(R.id.tvResult);
        tv.setText(String.format("%.2f g CO₂(it is dangerous as it emits radiation)", total));
    }
}
