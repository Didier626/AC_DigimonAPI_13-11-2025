package com.example.ac_digimonapi_13_11_2025.ui;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.ac_digimonapi_13_11_2025.R;
import com.example.ac_digimonapi_13_11_2025.models.Digimon;
import com.example.ac_digimonapi_13_11_2025.network.DigimonApiService;
import com.example.ac_digimonapi_13_11_2025.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final int REQ_EDIT = 1001;

    private RecyclerView recyclerDigimon;
    private ProgressBar progressBar;
    private TextView txtError;
    private Button btnVerEditados;
    private DigimonAdapter adapter;
    private List<Digimon> digimonList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerDigimon = findViewById(R.id.recyclerDigimon);
        progressBar = findViewById(R.id.progressBar);
        txtError = findViewById(R.id.txtError);
        btnVerEditados = findViewById(R.id.btnVerEditados);

        adapter = new DigimonAdapter(this, digimonList);
        recyclerDigimon.setLayoutManager(new LinearLayoutManager(this));
        recyclerDigimon.setAdapter(adapter);

        btnVerEditados.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditedDigimonActivity.class);
            startActivity(intent);
        });

        loadDigimon();
    }

    private void loadDigimon() {
        progressBar.setVisibility(View.VISIBLE);
        txtError.setVisibility(View.GONE);

        DigimonApiService service = RetrofitClient.getClient().create(DigimonApiService.class);
        service.getAllDigimon().enqueue(new Callback<List<Digimon>>() {
            @Override
            public void onResponse(Call<List<Digimon>> call, Response<List<Digimon>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    digimonList.clear();
                    digimonList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    txtError.setText("Error al cargar datos");
                    txtError.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<List<Digimon>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                txtError.setText("Fallo en la conexion");
                txtError.setVisibility(View.VISIBLE);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_EDIT && resultCode == RESULT_OK && data != null) {
            Digimon digimon = (Digimon) data.getSerializableExtra("digimon");
            int position = data.getIntExtra("position", -1);
            if (digimon != null && position >= 0) {
                adapter.updateDigimon(position, digimon);
            }
        }
    }
}