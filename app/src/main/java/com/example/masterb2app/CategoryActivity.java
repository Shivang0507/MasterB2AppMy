package com.example.masterb2app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CategoryActivity extends AppCompatActivity {
    RecyclerView recycler;
//Its an static array of category ids, names and images. another is dynamic array which will be fetched from the database. For now, we are using static array.


//to do things
    //1.view/Layout set karna -> verticle or horizontal
    //2. Adapter me data pass/set karna

    int[] categoryIdArray = {1, 2, 3};
    String[] categoryNameArray = {"Electronics", "Clothes", "Books"};
    int[] categoryImages = {R.drawable.electronics, R.drawable.clothes, R.drawable.books};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_category);

        recycler = findViewById(R.id.category_recycler);

        //1.view/Layout set kara -> verticle
        recycler.setLayoutManager(new LinearLayoutManager(CategoryActivity.this));

        //2. Adapter me data pass/set kara

        // we will create an CategoryAdapter class by hovering on CategoryAdapter after new and clicking on create class. so it will create a CategoryAdapter class with constructor in that class to accept the data from this activity.
        CategoryAdapter adapter = new CategoryAdapter(CategoryActivity.this, categoryIdArray, categoryNameArray, categoryImages);
        recycler.setAdapter(adapter);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}