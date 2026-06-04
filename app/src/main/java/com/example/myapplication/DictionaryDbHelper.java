package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DictionaryDbHelper extends SQLiteOpenHelper {

    // Nama database
    private static final String DATABASE_NAME = "dictionary.db";

    // Versi database
    private static final int DATABASE_VERSION = 1;

    // Nama tabel
    public static final String TABLE_NAME = "dictionary";

    // Nama kolom
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_ENGLISH = "english";
    public static final String COLUMN_INDONESIA = "indonesia";

    // Query membuat tabel
    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_ENGLISH + " TEXT NOT NULL UNIQUE, " +
                    COLUMN_INDONESIA + " TEXT NOT NULL" +
                    ");";

    // Constructor
    public DictionaryDbHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Dipanggil saat database pertama kali dibuat
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_SQL);
    }

    // Dipanggil saat versi database berubah
    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Method insert internal
    private void insert(SQLiteDatabase db,
                        String english,
                        String indonesia) {

        ContentValues cv = new ContentValues();

        cv.put(COLUMN_ENGLISH, english);
        cv.put(COLUMN_INDONESIA, indonesia);

        db.insert(TABLE_NAME, null, cv);
    }

    // Tambah data
    public long addEntry(String english,
                         String indonesia) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put(COLUMN_ENGLISH, english);
        cv.put(COLUMN_INDONESIA, indonesia);

        return db.insert(TABLE_NAME, null, cv);
    }

    // Cari terjemahan
    public String queryTranslation(String english) {

        SQLiteDatabase db = getReadableDatabase();

        String[] columns = {
                COLUMN_INDONESIA
        };

        String selection =
                COLUMN_ENGLISH + " = ?";

        String[] selectionArgs = {
                english
        };

        Cursor cursor = db.query(
                TABLE_NAME,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        String result = null;

        if (cursor != null) {

            if (cursor.moveToFirst()) {

                result = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                COLUMN_INDONESIA
                        )
                );
            }

            cursor.close();
        }

        return result;
    }

    // Ambil semua data
    public List<Word> listAll() {

        List<Word> result =
                new ArrayList<>();

        SQLiteDatabase db =
                getReadableDatabase();

        String[] columns = {
                COLUMN_ID,
                COLUMN_ENGLISH,
                COLUMN_INDONESIA
        };

        Cursor cursor = db.query(
                TABLE_NAME,
                columns,
                null,
                null,
                null,
                null,
                COLUMN_ENGLISH + " ASC"
        );

        if (cursor != null) {

            while (cursor.moveToNext()) {

                int id =
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(
                                        COLUMN_ID
                                )
                        );

                String english =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COLUMN_ENGLISH
                                )
                        );

                String indonesia =
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        COLUMN_INDONESIA
                                )
                        );

                result.add(
                        new Word(
                                id,
                                english,
                                indonesia
                        )
                );
            }

            cursor.close();
        }

        return result;
    }

    // Hapus data berdasarkan ID
    public int deleteById(int id) {

        SQLiteDatabase db =
                getWritableDatabase();

        return db.delete(
                TABLE_NAME,
                COLUMN_ID + " = ?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }

    // Update data berdasarkan ID
    public int updateEntry(int id,
                           String english,
                           String indonesia) {

        SQLiteDatabase db =
                getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put(COLUMN_ENGLISH, english);
        cv.put(COLUMN_INDONESIA, indonesia);

        return db.update(
                TABLE_NAME,
                cv,
                COLUMN_ID + " = ?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }
}