package com.example.projectjavaexamen;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ScheduleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        Button btnOpenScheduleSite = findViewById(R.id.btnOpenScheduleSite);
        btnOpenScheduleSite.setOnClickListener(v -> {
            // URL placeholder, can be changed to the actual schedule URL
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.usmba.ac.ma"));
            startActivity(browserIntent);
        });
    }
}
