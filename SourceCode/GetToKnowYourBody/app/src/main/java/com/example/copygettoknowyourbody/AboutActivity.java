package com.example.copygettoknowyourbody;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        //select the toolbar from the activity layout
        Toolbar toolbar= findViewById(R.id.activity_about_toolbar);
        setSupportActionBar(toolbar);

        //set title and enable up navigation in Action bar
        getSupportActionBar().setTitle("About");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        TextView textView=findViewById(R.id.activity_about_tv_app_description);
        textView.setText("Get To Know Your Body is an app that helps you track what you are taking daily as your diet " +
                "so you get to know what you are eating. It helps you to become more conscious about what are your daily " +
                "consumption in your diet so as to change or add additional diet to become energetic. " +
                "\nBeside food tracking feature, the user can input exercise details as well. And at the end of a day," +
                " the user can provide an energy level in the range of 0-100 which will track the energy level for each day. " +
                "Hence, the user will be mindful about their food diet and exercise in order to create that energy and how " +
                "they can change their food and exercise routine to create more energy.");

        TextView textView1=findViewById(R.id.activity_about_tv_developer_description);
        textView1.setText("Designed and developed by Topman Garbuja. This app is a project of our Charles Sturt University. " +
                "I am grateful to build this app with the help of my lecturer Rabin Gao and my friends Yaman Gurung, Ganesh Shrestha, Ujjwol Shrestha, " +
                "Samit Baral & Sudeep Acharya.");



    }

    //act based on menu item selection
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId())
        {
            case android.R.id.home:
                this.finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
