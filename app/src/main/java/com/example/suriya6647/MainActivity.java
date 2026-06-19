package com.example.suriya6647;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText eid, ename, edepartment, ephone;
    Button insert, read, update, delete;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eid = findViewById(R.id.eid);
        ename = findViewById(R.id.ename);
        edepartment = findViewById(R.id.edepartment);
        ephone = findViewById(R.id.ephone);

        insert = findViewById(R.id.insert);
        read = findViewById(R.id.read);
        update = findViewById(R.id.update);
        delete = findViewById(R.id.delete);

        db = new DatabaseHelper(this);

        // Insert
        insert.setOnClickListener(v -> {
            boolean inserted = db.insertStudent(
                    ename.getText().toString(),
                    edepartment.getText().toString(),
                    ephone.getText().toString()
            );

            if (inserted) {
                Toast.makeText(this,
                        "Inserted Successfully",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Insert Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Read
        read.setOnClickListener(v -> {
            Cursor res = db.getStudents();

            if (res.getCount() == 0) {
                Toast.makeText(this,
                        "No Data Found",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder data = new StringBuilder();

            while (res.moveToNext()) {
                data.append("ID : ")
                        .append(res.getString(0))
                        .append("\n");

                data.append("Name : ")
                        .append(res.getString(1))
                        .append("\n");

                data.append("Department : ")
                        .append(res.getString(2))
                        .append("\n");

                data.append("Phone : ")
                        .append(res.getString(3))
                        .append("\n\n");
            }

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(this);

            builder.setTitle("Student Details");
            builder.setMessage(data.toString());
            builder.show();
        });

        // Update
        update.setOnClickListener(v -> {
            boolean updated = db.updateStudent(
                    eid.getText().toString(),
                    ename.getText().toString(),
                    edepartment.getText().toString(),
                    ephone.getText().toString()
            );

            if (updated) {
                Toast.makeText(this,
                        "Updated Successfully",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Update Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Delete
        delete.setOnClickListener(v -> {
            int deleted = db.deleteStudent(
                    eid.getText().toString()
            );

            if (deleted > 0) {
                Toast.makeText(this,
                        "Deleted Successfully",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Delete Failed",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}