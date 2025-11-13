package com.example.ac_digimonapi_13_11_2025.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_digimonapi_13_11_2025.R;
import com.example.ac_digimonapi_13_11_2025.models.EditedDigimonStore;

public class EditedDigimonActivity extends AppCompatActivity {

    private RecyclerView recyclerEditedDigimon;
    private DigimonAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edited_digimon);

        recyclerEditedDigimon = findViewById(R.id.recyclerEditedDigimon);

        adapter = new DigimonAdapter(this, EditedDigimonStore.getEditedList());
        recyclerEditedDigimon.setLayoutManager(new LinearLayoutManager(this));
        recyclerEditedDigimon.setAdapter(adapter);
    }
}