package com.example.sqlitedb;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    TextInputEditText etUserid, etDesc;
    TextInputLayout taskLayout;
    Button btnInsert, btnShow, btnUpdate, btnDelete;
    TextView tvData;

    Dbhelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Bind Views
        etUserid = findViewById(R.id.Userid);
        taskLayout = findViewById(R.id.task);
        etDesc = findViewById(R.id.Task);

        btnInsert = findViewById(R.id.Insertid);
        btnShow = findViewById(R.id.showdata);
        btnUpdate = findViewById(R.id.update);
        btnDelete = findViewById(R.id.delete);
        tvData = findViewById(R.id.tvdata);

        db = new Dbhelper(this);

        // INSERT
        btnInsert.setOnClickListener(v -> {
            String userId = getText(etUserid);
            String task = getText(taskLayout);
            String desc = getText(etDesc);

            if (userId.isEmpty() || task.isEmpty() || desc.isEmpty()) {
                showToast("Please fill all fields");
                return;
            }

            if (db.insertData(userId, task, desc)) {
                showToast("Data Inserted Successfully");
                clearFields();
            } else {
                showToast("Insert Failed");
            }
        });

        // SHOW
        btnShow.setOnClickListener(v -> {
            Cursor cursor = db.showdata();

            if (cursor == null || cursor.getCount() == 0) {
                tvData.setText("No Data Found");
                return;
            }

            StringBuilder sb = new StringBuilder();
            while (cursor.moveToNext()) {
                sb.append("ID: ").append(cursor.getInt(0))
                        .append("\nUser ID: ").append(cursor.getString(1))
                        .append("\nTask: ").append(cursor.getString(2))
                        .append("\nDescription: ").append(cursor.getString(3))
                        .append("\n\n");
            }
            cursor.close();
            tvData.setText(sb.toString());
        });

        // UPDATE
        btnUpdate.setOnClickListener(v -> {
            String userId = getText(etUserid);
            String task = getText(taskLayout);
            String desc = getText(etDesc);

            if (userId.isEmpty()) {
                showToast("Enter User ID to Update");
                return;
            }

            if (db.updateData(userId, task, desc)) {
                showToast("Data Updated");
                clearFields();
            } else {
                showToast("Update Failed");
            }
        });

        // DELETE
        btnDelete.setOnClickListener(v -> {
            String userId = getText(etUserid);

            if (userId.isEmpty()) {
                showToast("Enter User ID to Delete");
                return;
            }

            if (db.deleteData(userId)) {
                showToast("Data Deleted");
                clearFields();
            } else {
                showToast("Delete Failed");
            }
        });
    }

    // Helper Methods
    private String getText(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }

    private String getText(TextInputLayout layout) {
        return layout.getEditText() == null ? "" : layout.getEditText().getText().toString().trim();
    }

    private void clearFields() {
        etUserid.setText("");
        taskLayout.getEditText().setText("");
        etDesc.setText("");
    }

    private void showToast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}