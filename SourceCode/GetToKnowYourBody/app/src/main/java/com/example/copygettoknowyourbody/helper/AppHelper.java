package com.example.copygettoknowyourbody.helper;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.core.content.FileProvider;

import com.example.copygettoknowyourbody.MainActivity;
import com.example.copygettoknowyourbody.model.Category;
import com.example.copygettoknowyourbody.model.DailyIntake;
import com.example.copygettoknowyourbody.model.EnergyLevel;

import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class AppHelper {
    //object to access sqlite database
    DatabaseHelper db;
    Context context;
    SimpleDateFormat ft =
            new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");


    public AppHelper(Context context)
    {
        this.context=context;
        this.db=new DatabaseHelper(context);
    }

    public void about(){

    }

    //share files
    public void share(){
        String[] filenames={"category.csv","daily_intake.csv","energy_level.csv"};
        ArrayList<Uri> arrayUri=new ArrayList<Uri>();

        for(String filename:filenames)
        {
            File path=new File(context.getFilesDir(),"csv_files");
            File file=new File(path,filename);
            Uri uri= FileProvider.getUriForFile(context,"com.example.copygettoknowyourbody.fileprovider", file);
            arrayUri.add(uri);
        }

        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND_MULTIPLE);
        sendIntent.putParcelableArrayListExtra(Intent.EXTRA_STREAM,arrayUri);
        sendIntent.setType("text/csv");
        sendIntent.putExtra(Intent.EXTRA_TEXT,"3 csv files: category, daily_intake & energy_level.");
        //let user choose the sharing platform
        Intent shareIntent = Intent.createChooser(sendIntent, "Sharing 3 csv files");
        context.startActivity(shareIntent);
    }

    public void createCsvFiles(){
        createCsvFileForCategory();
        createCsvFileForDailyIntake();
        createCsvFileForEnergyLevel();
    }

    private void createCsvFileForCategory(){
        List<Category> categoryList=db.getAllCategories();

        File path=new File(context.getFilesDir(),"csv_files");
        if(!path.exists())
            path.mkdir();
        File file=new File(path,"category.csv");
        try
        {
            FileWriter writer=new FileWriter(file);
            String line= Category.COLUMN_ID + "," +Category.COLUMN_Name + "\n";
            writer.write(line);
            for(Category category: categoryList)
            {
                //create line with commas for csv files and insert extra \" to ignore commas within the name of the category
                line=category.getId()+ ",\""+ category.getName() + "\"";
                //replace any new line character within the field data
                line=line.replace(System.getProperty("line.separator"),"");
                line=line+"\n";   // insert new line at the end of the line
                writer.write(line);
            }
            writer.flush();
            writer.close();
        }
        catch(Exception e){

        }
    }

    private void createCsvFileForDailyIntake(){
        List<DailyIntake> dailyIntakeList=db.getAllDailyIntake();

        File path=new File(context.getFilesDir(),"csv_files");
        if(!path.exists())
            path.mkdir();
        File file=new File(path,"daily_intake.csv");
        try
        {
            FileWriter writer=new FileWriter(file);
            String line= DailyIntake.COLUMN_ID + "," +DailyIntake.COLUMN_DESCRIPTION + "," + DailyIntake.COLUMN_DATE + "," + DailyIntake.COLUMN_CATEGORY_ID + "\n";
            writer.write(line);
            for(DailyIntake dailyIntake: dailyIntakeList)
            {
                //create line with commas for csv files and insert extra \" to ignore commas within the description of the daily intake
                line=dailyIntake.getId()+ ",\""+ dailyIntake.getDescription() + "\","+ft.format(dailyIntake.getDateTime()) + "," + dailyIntake.getCategory().getId();
                //replace any new line character within the field data
                line=line.replace(System.getProperty("line.separator"),"");
                line=line+"\n"; // insert new line at the end of the line
                writer.write(line);
            }
            writer.flush();
            writer.close();


        }
        catch(Exception e){

        }

    }

    private void createCsvFileForEnergyLevel(){
        List<EnergyLevel> energyLevelList=db.getAllEnergyLevel();

        File path=new File(context.getFilesDir(),"csv_files");
        if(!path.exists())
            path.mkdir();
        File file=new File(path,"energy_level.csv");
        try
        {
            FileWriter writer=new FileWriter(file);
            String line= EnergyLevel.COLUMN_ID + "," +EnergyLevel.COLUMN_LEVEL + ","+ EnergyLevel.COLUMN_DESCRIPTION + "," + EnergyLevel.COLUMN_DATE + "\n";
            writer.write(line);
            for(EnergyLevel energyLevel: energyLevelList)
            {
                //create line with commas for csv files and insert extra \" to ignore commas within the description of the energy level
                line=energyLevel.getId()+"," + energyLevel.getLevel() + ",\""+ energyLevel.getDescription() + "\","+ ft.format(energyLevel.getDate());
                //replace any new line character within the field data
                line=line.replace(System.getProperty("line.separator"),"");
                line=line+"\n";  // insert new line at the end of the line
                writer.write(line);
            }
            writer.flush();
            writer.close();


        }
        catch(Exception e){

        }

    }
}
