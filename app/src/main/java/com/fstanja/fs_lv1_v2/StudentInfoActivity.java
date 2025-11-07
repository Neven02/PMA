package com.fstanja.fs_lv1_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentInfoActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteSubject;
    private Button buttonNextStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_info);

        autoCompleteSubject = findViewById(R.id.autoCompleteSubject);
        buttonNextStudent = findViewById(R.id.buttonNextStudent);

        String[] subjects = {"Programiranje", "E-learning", "Baze podataka"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, subjects);
        autoCompleteSubject.setAdapter(adapter);

        String name = getIntent().getStringExtra("name");

        buttonNextStudent.setOnClickListener(v -> {
            String subject = autoCompleteSubject.getText().toString().trim();

            if (subject.isEmpty()) {
                Toast.makeText(this, "Molimo unesite predmet!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(this, SummaryActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("subject", subject);
                startActivity(intent);
            }
        });
    }
}
