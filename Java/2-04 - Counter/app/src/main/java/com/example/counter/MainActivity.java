package com.example.counter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int count;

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
        count = PreferenceManager.getCounter(this);

        TextView res = findViewById(R.id.resTxt);
        updateCount(res);

        Button addBtn = findViewById(R.id.addBtn);
        addBtn.setOnClickListener(v->{
            PreferenceManager.saveCounter(this, count+1);
            updateCount(res);
        });

        Button minBtn = findViewById(R.id.minBtn);
        minBtn.setOnClickListener(v->{
            PreferenceManager.saveCounter(this, count-1);
            updateCount(res);
        });

        Button resetBtn = findViewById(R.id.resetBtn);
        resetBtn.setOnClickListener(v->{
            PreferenceManager.resetCounter(this);
            updateCount(res);
        });
    }

    private void updateCount(TextView textView){
        count = PreferenceManager.getCounter(this);
        textView.setText(Integer.toString(count));
    }
}