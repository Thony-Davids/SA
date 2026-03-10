package com.example.minimalisticdesign;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    private ArrayList<Product> productList;
    private Context context;
    public ProductAdapter(Context context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView productImage;
        TextView productName, productPrice;

        public ViewHolder(@NonNull View itemview){
            super(itemview);

            productImage = itemview.findViewById(R.id.productImage);
            productName = itemview.findViewById(R.id.productName);
            productPrice = itemview.findViewById(R.id.productPrice);
        }
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.productName.setText("   "+product.getName());
        holder.productPrice.setText("   $ "+product.getPrice());

        Glide.with(context)
                .load(product.getImageUriString())
                .placeholder(android.R.drawable.ic_menu_gallery) // Built-in "gallery" icon
                .error(android.R.drawable.stat_notify_error)    // Built-in "error" icon
                .into(holder.productImage);

        holder.itemView.setOnClickListener(v->{
            Intent intent = new Intent(context, ProductDetailActivity.class);

            intent.putExtra("name", product.getName());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("image", product.getImageUriString());

            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
