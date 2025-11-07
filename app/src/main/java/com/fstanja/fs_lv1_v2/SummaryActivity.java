package com.fstanja.fs_lv1_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    private TextView textViewName, textViewSubject;
    private Button buttonBackToStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        textViewName = findViewById(R.id.textViewName);
        textViewSubject = findViewById(R.id.textViewSubject);
        buttonBackToStart = findViewById(R.id.buttonBackToStart);

        String name = getIntent().getStringExtra("name");
        String subject = getIntent().getStringExtra("subject");

        textViewName.setText("Ime: " + name);
        textViewSubject.setText("Predmet: " + subject);

        buttonBackToStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, PersonalInfoActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
