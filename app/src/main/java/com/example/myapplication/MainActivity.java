package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEnglish;
    private EditText etIndonesia;
    private TextView tvMessage;

    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Hubungkan XML ke Java
        etEnglish = findViewById(R.id.etEnglish);
        etIndonesia = findViewById(R.id.etIndonesia);
        tvMessage = findViewById(R.id.tvMessage);

        // Panggil database helper
        dbHelper = new DictionaryDbHelper(this);
    }

    // Tombol Translate
    public void translate(View view) {

        // Sembunyikan pesan lama
        tvMessage.setVisibility(View.GONE);

        // Ambil text dari EditText
        String english = etEnglish.getText().toString().trim();

        // Cari arti di database
        String indonesia = dbHelper.queryTranslation(english);

        // Kalau ditemukan
        if (indonesia != null) {

            etIndonesia.setText(indonesia);

        } else {

            // Kalau tidak ditemukan
            etIndonesia.setText("");

            tvMessage.setText("Data not found");

            tvMessage.setVisibility(View.VISIBLE);
        }
    }

    // Tombol Add Data
    public void addData(View view) {

        Intent intent = new Intent(this, AddDataActivity.class);

        startActivity(intent);
    }

    // Tombol View All
    public void viewAll(View view) {

        Intent intent = new Intent(this, WordListActivity.class);

        startActivity(intent);
    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (dbHelper != null) {

            dbHelper.close();
        }
    }
}