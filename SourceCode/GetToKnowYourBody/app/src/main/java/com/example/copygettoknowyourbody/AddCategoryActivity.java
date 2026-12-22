package com.example.copygettoknowyourbody;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.example.copygettoknowyourbody.controller.CategoryCtl;
import com.example.copygettoknowyourbody.model.Category;

public class AddCategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_category);

        //select the toolbar from the activity layout
        Toolbar toolbar= findViewById(R.id.activity_add_category_toolbar);
        setSupportActionBar(toolbar);

       //set title and enable up navigation in Action bar
        getSupportActionBar().setTitle("Add new category");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    //add custom menu: add_edit_menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.add_edit_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    //hide delete menu before display
    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        //hide delete menu
        menu.findItem(R.id.action_delete).setVisible(false);
        return super.onPrepareOptionsMenu(menu);
    }

    //act based on menu item selection
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId())
        {
            case android.R.id.home:
                this.finish();
                return true;
            case R.id.action_save:
                saveCategory();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    //save category
    public void saveCategory()
    {
        //find edittext and get text value
        EditText editText=findViewById(R.id.activity_add_category_et_category);
        String text=editText.getText().toString();

        //display message if there is no text
        //else save it
        if(text.trim().length()==0)
        {
            Toast.makeText(this,"Please write a new category..!", Toast.LENGTH_LONG).show();
        }
        else{
            CategoryCtl ctl=new CategoryCtl(this);
            Category category=new Category(ctl.getAll().size()+1,text);
            ctl.saveCategory(category);
            finish();
        }
    }
}
