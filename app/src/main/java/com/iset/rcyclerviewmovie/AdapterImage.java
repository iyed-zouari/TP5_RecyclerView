package com.iset.rcyclerviewmovie;// AdapterImage.java
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class AdapterImage extends RecyclerView.Adapter<AdapterImage.VH> {
    private List<Movie> movies;

    public AdapterImage(List<Movie> movies) { this.movies = movies; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Movie m = movies.get(position);
        holder.tvTitle.setText(m.getTitle());
        // si imgRes renseigné (exercice 2), on charge:
        if (m.getImgRes() != 0) {
            holder.img.setImageResource(m.getImgRes());
        }
        holder.itemView.setOnLongClickListener(v -> {
            // Toast example
            android.widget.Toast.makeText(v.getContext(), m.getTitle(), android.widget.Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public int getItemCount() { return movies.size(); }

    static class VH extends RecyclerView.ViewHolder {
        CircleImageView img;
        TextView tvTitle;
        VH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgMovie);
            tvTitle = itemView.findViewById(R.id.tvTitle2);
        }
    }
}
