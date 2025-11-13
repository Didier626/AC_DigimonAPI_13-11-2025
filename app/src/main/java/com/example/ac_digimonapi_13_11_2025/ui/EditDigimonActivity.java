package com.example.ac_digimonapi_13_11_2025.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import com.example.ac_digimonapi_13_11_2025.R;
import com.example.ac_digimonapi_13_11_2025.models.Digimon;
import com.example.ac_digimonapi_13_11_2025.models.EditedDigimonStore;

public class EditDigimonActivity extends AppCompatActivity {

    private EditText edtName;
    private EditText edtLevel;
    private EditText edtImg;
    private Button btnSave;

    private Digimon digimon;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_digimon);

        edtName = findViewById(R.id.edtName);
        edtLevel = findViewById(R.id.edtLevel);
        edtImg = findViewById(R.id.edtImg);
        btnSave = findViewById(R.id.btnSave);

        Intent intent = getIntent();
        digimon = (Digimon) intent.getSerializableExtra("digimon");
        position = intent.getIntExtra("position", -1);

        if (digimon != null) {
            edtName.setText(digimon.getName());
            edtLevel.setText(digimon.getLevel());
            edtImg.setText(digimon.getImg());
        }

        btnSave.setOnClickListener(v -> {
            if (digimon != null) {
                digimon.setName(edtName.getText().toString());
                digimon.setLevel(edtLevel.getText().toString());
                digimon.setImg(edtImg.getText().toString());
                EditedDigimonStore.addOrUpdate(digimon);
            }

            Intent result = new Intent();
            result.putExtra("digimon", digimon);
            result.putExtra("position", position);
            setResult(RESULT_OK, result);
            finish();
        });
    }
}