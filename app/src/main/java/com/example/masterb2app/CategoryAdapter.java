package com.example.masterb2app;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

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

    // in which class what things should be done
    @NonNull
    @Override
    //define layout (konsa layout lena hai) (item_category.xml)
    public CategoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_category, parent, false);
        return new ViewHolder(view);
    }

    //id define
    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            //if we write indViewById(R.id.category_image) the it will show an error because its an property of activity , not of adapter
            image = itemView.findViewById(R.id.category_image);
            name = itemView.findViewById(R.id.item_category_name);
        }
    }

    //set text and image
    @Override
    public void onBindViewHolder(@NonNull CategoryAdapter.ViewHolder holder, int position) {

        holder.image.setImageResource(categoryImages[position]);
        holder.name.setText(categoryNameArray[position]);
    }

    //define no. of count (kitne cards show karne hai)
    @Override
    public int getItemCount() {
        return categoryIdArray.length;
    }


}
