package com.example.masterb2app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class CategoryActivity extends AppCompatActivity {
    RecyclerView recycler;
//Its an static array of category ids, names and images. another is dynamic array which will be fetched from the database. For now, we are using static array.

    int[] categoryIdArray = {1, 2, 3};
    String[] categoryNameArray = {"Electronics", "Clothes", "Books"};
    int[] categoryImages = {R.drawable.electronics, R.drawable.clothes, R.drawable.books};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_category);

        recycler = findViewById(R.id.category_recycler);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}