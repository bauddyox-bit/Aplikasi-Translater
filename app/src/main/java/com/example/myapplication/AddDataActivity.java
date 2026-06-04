package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AddDataActivity extends AppCompatActivity {

    private EditText etEnglish;
    private EditText etIndonesia;
    private TextView tvAddMessage;

    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_data);

        // Hubungkan XML ke Java
        etEnglish = findViewById(R.id.etAddEnglish);
        etIndonesia = findViewById(R.id.etAddIndonesia);
        tvAddMessage = findViewById(R.id.tvAddMessage);

        // Panggil database helper
        dbHelper = new DictionaryDbHelper(this);

        // Tombol
        Button btnSave = findViewById(R.id.btnSave);
        Button btnBack = findViewById(R.id.btnBack);

        // Klik Save
        btnSave.setOnClickListener(v -> saveData());

        // Klik Back
        btnBack.setOnClickListener(v -> finish());
    }

    // Method simpan data
    private void saveData() {

        // Sembunyikan pesan lama
        tvAddMessage.setVisibility(View.GONE);

        // Ambil input
        String english = etEnglish.getText().toString().trim();

        String indonesia = etIndonesia.getText().toString().trim();

        // Validasi English kosong
        if (english.isEmpty()) {

            tvAddMessage.setText("English word cannot be empty");

            tvAddMessage.setVisibility(View.VISIBLE);

            etEnglish.requestFocus();

            return;
        }

        // Validasi Indonesia kosong
        if (indonesia.isEmpty()) {

            tvAddMessage.setText("Indonesia word cannot be empty");

            tvAddMessage.setVisibility(View.VISIBLE);

            etIndonesia.requestFocus();

            return;
        }

        // Simpan data
        long id = dbHelper.addEntry(english, indonesia);

        // Kalau gagal
        if (id == -1) {

            tvAddMessage.setText(
                    "Failed to save. Maybe word already exists."
            );

            tvAddMessage.setVisibility(View.VISIBLE);

        } else {

            // Kalau berhasil
            tvAddMessage.setText("Saved");

            tvAddMessage.setVisibility(View.VISIBLE);

            // Kosongkan input
            etEnglish.setText("");
            etIndonesia.setText("");

            // Tutup activity
            tvAddMessage.postDelayed(() -> finish(), 800);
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