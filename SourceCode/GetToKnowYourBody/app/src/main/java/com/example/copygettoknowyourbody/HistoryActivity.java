package com.example.copygettoknowyourbody;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;

import com.example.copygettoknowyourbody.ui.main.HistoryActivitySectionsPagerAdapter;
import com.google.android.material.tabs.TabLayout;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class HistoryActivity extends AppCompatActivity {
    Date date;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        //get date and format it
        String dateInString=getIntent().getExtras().getString("date");
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        try
        {
            date=formatter.parse(dateInString);
        }
        catch(ParseException e){
            e.printStackTrace();
        }
        formatter=new SimpleDateFormat("dd MMM yyyy");

        //select the toolbar from the activity layout
        Toolbar toolbar= findViewById(R.id.activity_history_toolbar);
        setSupportActionBar(toolbar);

        //set title and enable up navigation in Action bar
        getSupportActionBar().setTitle("History | " + formatter.format(date));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        //create and set up viewpager and tab layout
        HistoryActivitySectionsPagerAdapter sectionsPagerAdapter = new HistoryActivitySectionsPagerAdapter(this, getSupportFragmentManager(),date);
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);

        //get custom view for the tab layout
        View view1 = getLayoutInflater().inflate(R.layout.custom_tab, null);
        View view2 = getLayoutInflater().inflate(R.layout.custom_tab, null);

        view1.findViewById(R.id.icon).setBackgroundResource(R.drawable.ic_tab_dailyintake);
        TextView tabTextView = view1.findViewById(R.id.tabText);
        tabTextView.setText("Daily Intake");
        tabs.getTabAt(0).setCustomView(view1);

        view2.findViewById(R.id.icon).setBackgroundResource(R.drawable.ic_tab_energylevel);
        TextView tabTextView1 = view2.findViewById(R.id.tabText);
        tabTextView1.setText("Energy level");
        tabs.getTabAt(1).setCustomView(view2);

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