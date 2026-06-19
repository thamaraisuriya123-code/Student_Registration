package com.example.suriya6647;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "StudentDB.db";
    public static final String TABLE_NAME = "students";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE_NAME + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "name TEXT, " +
                        "dept TEXT, " +
                        "phone TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Insert Student
    public boolean insertStudent(String name, String dept, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("dept", dept);
        cv.put("phone", phone);

        long result = db.insert(TABLE_NAME, null, cv);

        return result != -1;
    }

    // View All Students
    public Cursor getStudents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    // Update Student
    public boolean updateStudent(String id, String name, String dept, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("dept", dept);
        cv.put("phone", phone);

        int result = db.update(
                TABLE_NAME,
                cv,
                "id=?",
                new String[]{id}
        );

        return result > 0;
    }

    // Delete Student
    public Integer deleteStudent(String id) {
        SQLiteDatabase db = this.getWritableDatabase();

        return db.delete(
                TABLE_NAME,
                "id=?",
                new String[]{id}
        );
    }
}