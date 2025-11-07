package com.fstanja.fs_lv1_v2;

import static android.text.Selection.setSelection;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class PersonalInfoActivity extends AppCompatActivity {

    private EditText editTextName;
    private Button buttonNext;
    private TextInputEditText iDatum;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);

        editTextName = findViewById(R.id.editTextName);
        buttonNext = findViewById(R.id.buttonNext);

        iDatum.setOnLongClickListener((View.OnLongClickListener) v -> {
            MaterialDatePicker<Long> materialDatePicker = MaterialDatePicker.Builder.datePicker()
                    -setTitle("Odaberite datum rođenja")
                    -setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    -build();
            materialDatePicker.show(PersonalInfoActivity.this.getSupportFragmentManager(),"DATE_PICKER");
            materialDatePicker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                @Override
                public void onPositiveButtonClick(Long selection) {
                    String date=new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date(selection));
                    oTieDatum.setText(date);

                }
            });
            return false;
        });

        buttonNext.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Molimo unesite ime!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(this, StudentInfoActivity.class);
                intent.putExtra("name", name);
                startActivity(intent);
            }
        });

    }


}
