package com.example.copygettoknowyourbody.model;

import java.util.Date;
public class DailyIntake {
    //these variables are used for Database only
    public static final String TABLE_NAME = "dailyintake";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_CATEGORY_ID = "category_id";
    public static final String CREATE_TABLE="CREATE TABLE " + TABLE_NAME + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            COLUMN_DESCRIPTION + " TEXT, " +
            COLUMN_DATE + " TEXT ," +
            COLUMN_CATEGORY_ID + " INTEGER);";



    private int id;
    private String description;
    private Date dateTime;
    private Category category;

    public DailyIntake(int id, String description, Date dateTime)
    {
        this.id=id;
        this.description=description;
        this.dateTime=dateTime;
    }

    public DailyIntake(int id, String description, Date dateTime,Category category)
    {
        this.id=id;
        this.description=description;
        this.dateTime=dateTime;
        this.category=category;
    }
    //return id
    public int getId() {
        return id;
    }

    //return date time
    public Date getDateTime() {
        return dateTime;
    }

    //return description
    public String getDescription() {
        return description;
    }

    //return category
    public Category getCategory() {
        return category;
    }

    //set id
   // public void setId(int id) {
  //      this.id = id;
  //  }

    //set category
    public void setCategory(Category category) {
        this.category = category;
    }

    //set datetime
    public void setDateTime(Date dateTime) {
        this.dateTime = dateTime;
    }

    //set description
    public void setDescription(String description) {
        this.description = description;
    }
}
