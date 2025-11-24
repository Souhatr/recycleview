package com.example.recyclerviewmovie;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Adapter extends RecyclerView.Adapter<Adapter.MyViewHolder> {
    List<Movie> movieList;
    public Adapter(List<Movie> movieList) {
        this.movieList = movieList;
    }
    @NonNull
    @Override
    public Adapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.my_row, parent, false);
        return new MyViewHolder(view);
    }
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView nom, genre, year;

        public MyViewHolder(View itemView) {
            super(itemView);
            nom = itemView.findViewById(R.id.textName);
            genre = itemView.findViewById(R.id.textGenre);
            year = itemView.findViewById(R.id.textYear);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter.MyViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.nom.setText(movie.getNom());
        holder.genre.setText(movie.getGenre());
        holder.year.setText(movie.getYear());
        holder.itemView.setOnLongClickListener(v -> {
            Toast.makeText(v.getContext(),
                    "Film sélectionné : "      + movie.getNom(),
                    Toast.LENGTH_SHORT).show();
            return true; // true = l’événement est consommé
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }
}
