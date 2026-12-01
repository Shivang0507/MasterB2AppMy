package com.example.masterb2app;


import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Work to do
//1.Extend category adapter with RecyclerView.Adapter<CategoryAdapter.ViewHolder>
//2.replace CategoryActivity with context
//3.declare all arguments in constructor
//4.initialize all declared arguments in constructor
//5.implement methods from the suggestion
//6. create a view holder class inside the category adapter class and extend it with recyclerview viewholder
//7.implement super cell from the suggestion
//8.cut viewholder class and paste it below onCrateviewHolder

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    //why all this bellow thing ? => because we need to use different class's variables in this class. so we need to declare them here and initialize them in constructor.
    Context context;
    int[] categoryIdArray;
    String[] categoryNameArray;
    int[] categoryImages;
    //Constructor to accept the data from CategoryActivity
    public CategoryAdapter(Context context, int[] categoryIdArray, String[] categoryNameArray, int[] categoryImages) {
        this.context = context; //this keyword is used to refer to the current instance of the class.
        this.categoryIdArray = categoryIdArray;
        this.categoryNameArray = categoryNameArray;
        this.categoryImages = categoryImages;
    }

    @NonNull
    @Override
    public CategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryAdapter.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }


}
