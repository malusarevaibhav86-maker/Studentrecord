package com.example.sqlitedb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Dbhelper extends SQLiteOpenHelper {

    // Database Info
    public static final String DBNAME = "TaskDB.db";
    public static final String TABLE_NAME = "tasks";

    public Dbhelper(Context context) {
        super(context, DBNAME, null, 1);
    }

    public Dbhelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE_NAME +
                        " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "userid TEXT, " +
                        "task TEXT, " +
                        "description TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ✅ INSERT DATA
    public boolean insertData(String userId, String task, String desc) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("userid", userId);
        cv.put("task", task);
        cv.put("description", desc);

        long result = db.insert(TABLE_NAME, null, cv);
        return result != -1;
    }

    // ✅ UPDATE DATA
    public boolean updateData(String userId, String task, String desc) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("task", task);
        cv.put("description", desc);

        int result = db.update(
                TABLE_NAME,
                cv,
                "userid = ?",
                new String[]{userId}
        );
        return result > 0;
    }

    // ✅ DELETE DATA
    public boolean deleteData(String userId) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_NAME,
                "userid = ?",
                new String[]{userId}
        );
        return result > 0;
    }

    // ✅ SHOW DATA
    public Cursor showdata() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }
}