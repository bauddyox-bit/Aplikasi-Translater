package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditWordActivity extends AppCompatActivity {

    private EditText etEnglish;
    private EditText etIndonesia;
    private Button btnUpdate;

    private DictionaryDbHelper dbHelper;

    private int wordId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit_word);

        etEnglish = findViewById(R.id.etEnglish);
        etIndonesia = findViewById(R.id.etIndonesia);
        btnUpdate = findViewById(R.id.btnUpdate);

        dbHelper = new DictionaryDbHelper(this);

        wordId = getIntent().getIntExtra("id", -1);

        String english =
                getIntent().getStringExtra("english");

        String indonesia =
                getIntent().getStringExtra("indonesia");

        etEnglish.setText(english);
        etIndonesia.setText(indonesia);

        btnUpdate.setOnClickListener(v -> {

            String newEnglish =
                    etEnglish.getText().toString().trim();

            String newIndonesia =
                    etIndonesia.getText().toString().trim();

            if (newEnglish.isEmpty()
                    || newIndonesia.isEmpty()) {

                Toast.makeText(
                        this,
                        "Data tidak boleh kosong",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int result =
                    dbHelper.updateEntry(
                            wordId,
                            newEnglish,
                            newIndonesia
                    );

            if (result > 0) {

                Toast.makeText(
                        this,
                        "Data berhasil diupdate",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            } else {

                Toast.makeText(
                        this,
                        "Gagal update data",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}