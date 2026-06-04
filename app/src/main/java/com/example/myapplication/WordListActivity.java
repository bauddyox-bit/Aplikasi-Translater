package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class WordListActivity extends AppCompatActivity {

    private ListView lvWords;
    private EditText etSearch;
    private TextView tvEmpty;

    private ArrayAdapter<String> adapter;

    private final List<Word> words = new ArrayList<>();
    private final List<String> entries = new ArrayList<>();

    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_word_list);

        dbHelper = new DictionaryDbHelper(this);

        lvWords = findViewById(R.id.lvWords);
        tvEmpty = findViewById(R.id.tvEmpty);
        etSearch = findViewById(R.id.etSearch);

        Button btnBack =
                findViewById(R.id.btnBack);

        Button btnDeleteSelected =
                findViewById(R.id.btnDeleteSelected);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_single_choice,
                entries
        );

        lvWords.setAdapter(adapter);
        lvWords.setChoiceMode(
                ListView.CHOICE_MODE_SINGLE
        );

        // Klik item untuk edit
        lvWords.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Word w = words.get(position);

                    Intent intent =
                            new Intent(
                                    WordListActivity.this,
                                    EditWordActivity.class
                            );

                    intent.putExtra("id", w.id);
                    intent.putExtra("english", w.english);
                    intent.putExtra("indonesia", w.indonesia);

                    startActivity(intent);
                }
        );

        // Tombol back
        btnBack.setOnClickListener(v -> finish());

        // Tombol delete
        btnDeleteSelected.setOnClickListener(
                v -> showDeleteConfirmation()
        );

        // Search
        etSearch.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        adapter.getFilter().filter(s);
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                });

        loadWords();
    }

    private void showDeleteConfirmation() {

        int pos =
                lvWords.getCheckedItemPosition();

        if (pos == ListView.INVALID_POSITION) {

            new AlertDialog.Builder(this)
                    .setTitle("Peringatan")
                    .setMessage(
                            "Pilih data terlebih dahulu."
                    )
                    .setPositiveButton(
                            "OK",
                            null
                    )
                    .show();

            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage(
                        "Apakah Anda yakin ingin menghapus data ini?"
                )
                .setPositiveButton(
                        "Ya",
                        (dialog, which) ->
                                deleteSelected()
                )
                .setNegativeButton(
                        "Tidak",
                        null
                )
                .show();
    }

    private void deleteSelected() {

        int pos =
                lvWords.getCheckedItemPosition();

        if (pos == ListView.INVALID_POSITION)
            return;

        if (pos < 0 || pos >= words.size())
            return;

        Word w = words.get(pos);

        int deleted =
                dbHelper.deleteById(w.id);

        if (deleted > 0) {

            words.remove(pos);
            entries.remove(pos);

            adapter.notifyDataSetChanged();

            lvWords.clearChoices();

            updateEmptyView();
        }
    }

    @Override
    protected void onResume() {

        super.onResume();

        loadWords();
    }

    private void loadWords() {

        List<Word> list =
                dbHelper.listAll();

        words.clear();
        entries.clear();

        if (list != null) {

            for (Word w : list) {

                words.add(w);

                entries.add(
                        w.english
                                + " → "
                                + w.indonesia
                );
            }
        }

        adapter.notifyDataSetChanged();

        updateEmptyView();
    }

    private void updateEmptyView() {

        if (entries.isEmpty()) {

            tvEmpty.setVisibility(
                    View.VISIBLE
            );

        } else {

            tvEmpty.setVisibility(
                    View.GONE
            );
        }
    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (dbHelper != null) {

            dbHelper.close();
        }
    }
}