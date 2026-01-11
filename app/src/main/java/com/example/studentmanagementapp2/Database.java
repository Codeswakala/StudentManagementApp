package com.example.studentmanagementapp2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class Database extends SQLiteOpenHelper{
    public static final String DB_name = "student_database.db";
    public static final String Table_name = "students";
    public Database(Context context){

        super(context, DB_name,null,1);
    }
    @Override
    public void onCreate(SQLiteDatabase db){
        String CreateTable =
                "CREATE TABLE IF NOT EXISTS " +Table_name+ "(" + "Reg_no TEXT PRIMARY KEY "+
                ",Name TEXT "+",Course TEXT" + ",Department TEXT)";
        db.execSQL(CreateTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + Table_name);
    }

}
