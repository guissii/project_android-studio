package com.example.projectjavaexamen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ClubDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_club_detail);

        TextView tvClubTitle = findViewById(R.id.tvClubTitle);
        TextView tvClubDescription = findViewById(R.id.tvClubDescription);
        Button btnBack = findViewById(R.id.btnBack);

        String title = getIntent().getStringExtra("CLUB_TITLE");
        String description = getIntent().getStringExtra("CLUB_DESC");

        if (title != null) tvClubTitle.setText(title);
        if (description != null) tvClubDescription.setText(description);

        btnBack.setOnClickListener(v -> finish());
    }
}
