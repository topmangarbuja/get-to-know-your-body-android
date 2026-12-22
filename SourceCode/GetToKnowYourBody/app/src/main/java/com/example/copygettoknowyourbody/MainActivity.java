package com.example.copygettoknowyourbody;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import com.example.copygettoknowyourbody.helper.AppHelper;
import com.example.copygettoknowyourbody.ui.main.MainActivitySectionsPagerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {
    private int mYear, mMonth, mDay;
    Date date;
    AppHelper appHelper=new AppHelper(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar=(Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        MainActivitySectionsPagerAdapter sectionsPagerAdapter = new MainActivitySectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(viewPager);

        //get custom view for the tab layout
        View view1 = getLayoutInflater().inflate(R.layout.custom_tab, null);
        View view2 = getLayoutInflater().inflate(R.layout.custom_tab, null);
        View view3 = getLayoutInflater().inflate(R.layout.custom_tab, null);

        //
        view1.findViewById(R.id.icon).setBackgroundResource(R.drawable.ic_tab_category);
        TextView tabTextView = view1.findViewById(R.id.tabText);
        tabTextView.setText("Category");
        tabs.getTabAt(0).setCustomView(view1);

        view2.findViewById(R.id.icon).setBackgroundResource(R.drawable.ic_tab_dailyintake);
        TextView tabTextView1 = view2.findViewById(R.id.tabText);
        tabTextView1.setText("Daily Intake");
        tabs.getTabAt(1).setCustomView(view2);

       view3.findViewById(R.id.icon).setBackgroundResource(R.drawable.ic_tab_energylevel);
        TextView tabTextView2 = view3.findViewById(R.id.tabText);
        tabTextView2.setText("Energy level");
        tabs.getTabAt(2).setCustomView(view3);


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.main_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId())
        {
            case R.id.action_calendar:
                datePicker();
                return true;
            case R.id.action_share:
                share();
                return true;
            case R.id.action_about:
                startActivity(new Intent(this,AboutActivity.class));
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    //display DatePickerDialog
    private void datePicker(){
        // Get Current Date
        final Calendar c = Calendar.getInstance();
        mYear = c.get(Calendar.YEAR);
        mMonth = c.get(Calendar.MONTH);
        mDay = c.get(Calendar.DAY_OF_MONTH);
        final Context context=this;

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,R.style.DatePickerDialogTheme,
                new DatePickerDialog.OnDateSetListener() {

                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        //set year,month and day
                        mYear=year;
                        mMonth=monthOfYear;
                        mDay=dayOfMonth;

                        c.set(mYear, mMonth, mDay, 0,0);
                        date=c.getTime();
                        SimpleDateFormat ft =
                                new SimpleDateFormat("yyyy-MM-dd");


                        Intent intent=new Intent(context, HistoryActivity.class);
                        intent.putExtra("date", ft.format(date));
                        context.startActivity(intent);
                    }
                }, mYear, mMonth, mDay);

        //display the date picker dialog
        datePickerDialog.show();
    }

    //create and share csv files
    public void share()
    {
        appHelper.createCsvFiles();
        appHelper.share();
    }

}