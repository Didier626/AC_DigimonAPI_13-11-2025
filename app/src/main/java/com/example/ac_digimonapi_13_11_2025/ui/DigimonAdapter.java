package com.example.ac_digimonapi_13_11_2025.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.ac_digimonapi_13_11_2025.R;
import com.example.ac_digimonapi_13_11_2025.models.Digimon;

import java.util.List;

public class DigimonAdapter extends RecyclerView.Adapter<DigimonAdapter.DigimonViewHolder> {

    private Context context;
    private List<Digimon> digimonList;

    public DigimonAdapter(Context context, List<Digimon> digimonList) {
        this.context = context;
        this.digimonList = digimonList;
    }

    @NonNull
    @Override
    public DigimonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_digimon, parent, false);
        return new DigimonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DigimonViewHolder holder, int position) {
        Digimon digimon = digimonList.get(position);
        holder.txtName.setText(digimon.getName());
        holder.txtLevel.setText(digimon.getLevel());
        Glide.with(context)
                .load(digimon.getImg())
                .into(holder.imgDigimon);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditDigimonActivity.class);
            intent.putExtra("digimon", digimon);
            intent.putExtra("position", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return digimonList != null ? digimonList.size() : 0;
    }

    public void updateDigimon(int position, Digimon digimon) {
        digimonList.set(position, digimon);
        notifyItemChanged(position);
    }

    static class DigimonViewHolder extends RecyclerView.ViewHolder {
        ImageView imgDigimon;
        TextView txtName;
        TextView txtLevel;

        public DigimonViewHolder(@NonNull View itemView) {
            super(itemView);
            imgDigimon = itemView.findViewById(R.id.imgDigimon);
            txtName = itemView.findViewById(R.id.txtName);
            txtLevel = itemView.findViewById(R.id.txtLevel);
        }
    }
}