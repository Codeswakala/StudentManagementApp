package com.example.studentmanagementapp2;

import android.content.ContentValues;
import android.database.Cursor;
import android.widget.*;
import android.widget.EditText;
import android.widget.Button;
import android.os.Bundle;
import android.database.sqlite.SQLiteDatabase;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{

    EditText etReg_no;
    EditText etName;
    EditText etCourse;
    EditText etDepartment;
    Button btnAdd,btnView,btnUpdate,btnDelete;
    Database Database;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Database = new Database(this);

        etReg_no = findViewById(R.id.etReg_no);
        etName = findViewById(R.id.etName);
        etCourse = findViewById(R.id.etCourse);
        etDepartment = findViewById(R.id.etDepartment);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        btnAdd.setOnClickListener(v -> addStudents());
        btnView.setOnClickListener(v -> viewStudents());
        btnUpdate.setOnClickListener(v -> updateStudent());
        btnDelete.setOnClickListener(v -> deleteStudent());
    }
    public void clearFields(){
        etReg_no.setText("");
        etName.setText("");
        etCourse.setText("");
        etDepartment.setText("");
        etReg_no.requestFocus();
    }

    private void addStudents(){
        SQLiteDatabase database = Database.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("Reg_no",etReg_no.getText().toString());
        cv.put("Name",etName.getText().toString());
        cv.put("Course",etCourse.getText().toString());
        cv.put("Department",etDepartment.getText().toString());
        long result = database.insert(Database.Table_name,null,cv);
        if(result != -1) {
            Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show();
            clearFields();
        }
        else{
            Toast.makeText(this,"Error adding student",Toast.LENGTH_SHORT).show();
        }
    }
    private void viewStudents(){
        SQLiteDatabase database = Database.getReadableDatabase();
        Cursor c = database.rawQuery("SELECT * FROM "+Database.Table_name,null);
        if (c.getCount() == 0){
            Toast.makeText(this,"No records found",Toast.LENGTH_SHORT).show();
            c.close();
            return;
        }
        StringBuilder data = new StringBuilder();
        while(c.moveToNext()){
            data.append("Reg_no:").append(c.getString(c.getColumnIndexOrThrow("Reg_no"))).append("\n").
            append("Name:").append(c.getString(c.getColumnIndexOrThrow("Name"))).append("\n").
            append("Course:").append(c.getString(c.getColumnIndexOrThrow("Course"))).append("\n").
            append("Department:").append(c.getString(c.getColumnIndexOrThrow("Department"))).append("\n\n");
        }
        c.close();
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Student Records");
        builder.setMessage(data.toString());
        builder.setPositiveButton("OK",null);
        builder.show();
    }

    private void updateStudent() {
        SQLiteDatabase database = Database.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("Name", etName.getText().toString());
        cv.put("Course", etCourse.getText().toString());
        cv.put("Department", etDepartment.getText().toString());

        int rows = database.update(Database.Table_name, cv, "Reg_no = ?", new String[]{etReg_no.getText().toString()});
        if (rows > 0) {
            Toast.makeText(this, "Student updated", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteStudent(){
        SQLiteDatabase database = Database.getWritableDatabase();
        int rows = database.delete(Database.Table_name,"Reg_no = ?",new String[]{etReg_no.getText().toString()});
        if (rows > 0){
            Toast.makeText(this,"Student Deleted",Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(this,"Student not found",Toast.LENGTH_SHORT).show();
        }
    }

}