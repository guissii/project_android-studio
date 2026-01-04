package com.example.projectjavaexamen;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        String name = getIntent().getStringExtra("USER_NAME");
        String role = getIntent().getStringExtra("USER_ROLE");
        if (name != null) {
            tvWelcomeUser.setText(String.format(getString(R.string.toast_welcome), name + " - " + (role != null ? role : "")));
        }

        // Using View for Cards since we don't need specific CardView methods here, just OnClickListener
        View cardModules = findViewById(R.id.cardModules);
        View cardWebsite = findViewById(R.id.cardWebsite);
        View cardSchedule = findViewById(R.id.cardSchedule);
        View cardLife = findViewById(R.id.cardLife);
        View cardAbout = findViewById(R.id.cardAbout);

        cardModules.setOnClickListener(v -> {
            Intent intent = new Intent(this, ModulesActivity.class);
            startActivity(intent);
        });

        cardWebsite.setOnClickListener(v -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.usmba.ac.ma"));
            startActivity(browserIntent);
        });

        cardSchedule.setOnClickListener(v -> {
            Intent intent = new Intent(this, ScheduleActivity.class);
            startActivity(intent);
        });

        cardLife.setOnClickListener(v -> {
            Intent intent = new Intent(this, LifeActivity.class);
            startActivity(intent);
        });

        cardAbout.setOnClickListener(v -> {
            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setIcon(R.drawable.ic_info)
                    .setTitle(getString(R.string.btn_about))
                    .setMessage(getString(R.string.dialog_message))
                    .setPositiveButton(getString(R.string.btn_modules), (d, w) -> {
                        Intent intent = new Intent(this, ModulesActivity.class);
                        startActivity(intent);
                    })
                    .setNegativeButton(getString(R.string.btn_website), (d, w) -> {
                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.usmba.ac.ma"));
                        startActivity(browserIntent);
                    })
                    .setNeutralButton(getString(R.string.dialog_close), (d, w) -> d.dismiss())
                    .show();
        });
    }
}
