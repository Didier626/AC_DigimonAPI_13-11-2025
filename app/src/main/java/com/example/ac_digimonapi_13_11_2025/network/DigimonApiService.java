package com.example.ac_digimonapi_13_11_2025.network;

import com.example.ac_digimonapi_13_11_2025.models.Digimon;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface DigimonApiService {
    @GET("api/digimon")
    Call<List<Digimon>> getAllDigimon();
}