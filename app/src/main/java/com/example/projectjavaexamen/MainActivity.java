package com.example.projectjavaexamen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etName = findViewById(R.id.etName);
        RadioGroup radioGroupRole = findViewById(R.id.radioGroupRole);
        RadioButton radioStudent = findViewById(R.id.radioStudent);
        RadioButton radioTeacher = findViewById(R.id.radioTeacher);
        Button btnEnter = findViewById(R.id.btnEnter);

        btnEnter.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String role;
            if (radioStudent.isChecked()) {
                role = getString(R.string.radio_student);
            } else if (radioTeacher.isChecked()) {
                role = getString(R.string.radio_teacher);
            } else {
                role = getString(R.string.radio_student);
            }

            if (name.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_name_empty), Toast.LENGTH_SHORT).show();
            } else {
                String welcome = String.format(getString(R.string.toast_welcome), name + " - " + role);
                Toast.makeText(this, welcome, Toast.LENGTH_LONG).show();

                Intent intent = new Intent(this, MenuActivity.class);
                intent.putExtra("USER_NAME", name);
                intent.putExtra("USER_ROLE", role);
                startActivity(intent);
                finish();
            }
        });
    }
}
