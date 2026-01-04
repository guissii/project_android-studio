package com.example.projectjavaexamen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class LifeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_life);

        setupClubCard(R.id.cardNeurosec, "Club NeuroSec", getString(R.string.desc_neurosec));
        setupClubCard(R.id.cardOlympiades, "Club Olympiades", getString(R.string.desc_olympiades));
        setupClubCard(R.id.cardAde, "Club ADE", getString(R.string.desc_ade));
        setupClubCard(R.id.cardEnactus, "Club Enactus", getString(R.string.desc_enactus));
        setupClubCard(R.id.cardRobotics, "Club Robotics", getString(R.string.desc_robotics));
    }

    private void setupClubCard(int cardId, String title, String description) {
        MaterialCardView card = findViewById(cardId);
        card.setOnClickListener(v -> {
            Intent intent = new Intent(this, ClubDetailActivity.class);
            intent.putExtra("CLUB_TITLE", title);
            intent.putExtra("CLUB_DESC", description);
            startActivity(intent);
        });
    }
}
