package com.example.copygettoknowyourbody.model;

import java.util.Date;

public class EnergyLevel {
    //these variables are used for Database only
    public static final String TABLE_NAME = "energylevel";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_LEVEL = "level";
    public static final String CREATE_TABLE="CREATE TABLE " + TABLE_NAME + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            COLUMN_LEVEL + " INTEGER, " +
            COLUMN_DESCRIPTION + " TEXT, " +
            COLUMN_DATE + " TEXT);";

    //private fields
    private int id;
    private int level;
    private String description;
    private Date date;

    //constructors
    public EnergyLevel(int id, int level,String description, Date date)
    {
        this.id=id;
        this.level=level;
        this.description=description;
        this.date=date;
    }

    public EnergyLevel(int level,String description, Date date)
    {
        this.level=level;
        this.description=description;
        this.date=date;
    }
    //return id
    public int getId() {
        return id;
    }

    //return date time
    public Date getDate() {
        return date;
    }

    //return description
    public String getDescription() {
        return description;
    }

    //return level
    public int getLevel() {
        return level;
    }

    //set id
    // public void setId(int id) {
    //      this.id = id;
    //  }

    //set level
    public void setLevel(int level) {
        this.level = level;
    }

    //set datetime
    public void setDate(Date date) {
        this.date = date;
    }

    //set description
    public void setDescription(String description) {
        this.description = description;
    }
}
