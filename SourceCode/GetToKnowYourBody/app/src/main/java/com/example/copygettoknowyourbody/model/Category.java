package com.example.copygettoknowyourbody.model;

import androidx.annotation.NonNull;

public class Category {
    //these variables are used for Database only
    public static final String TABLE_NAME = "category";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_Name = "name";
    public static final String CREATE_TABLE="CREATE TABLE " + TABLE_NAME + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            COLUMN_Name + " TEXT);";







    //private variables
    private int id;
    private String name;

    //constructors
    public Category(){}
    public Category(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    //return id
    public int getId(){
        return id;
    }

    //set name
    public void setName(String name) {
        this.name = name;
    }

    //get name
    public String getName() {
        return name;
    }

    @NonNull
    @Override
    public String toString() {
        return name.toUpperCase();
    }
}
