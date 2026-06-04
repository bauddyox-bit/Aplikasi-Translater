package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WordAdapter
        extends RecyclerView.Adapter<WordAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Word word);
    }

    private final List<Word> words;
    private final OnItemClickListener listener;

    public WordAdapter(
            List<Word> words,
            OnItemClickListener listener) {

        this.words = words;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_word,
                                parent,
                                false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Word word = words.get(position);

        holder.tvWord.setText(
                word.english + " → " + word.indonesia
        );

        holder.itemView.setOnClickListener(
                v -> listener.onItemClick(word)
        );
    }

    @Override
    public int getItemCount() {
        return words.size();
    }

    static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvWord;

        public ViewHolder(@NonNull View itemView) {

            super(itemView);

            tvWord =
                    itemView.findViewById(
                            R.id.tvWord
                    );
        }
    }
}