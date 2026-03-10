package com.example.minimalisticdesign;

import android.app.ComponentCaller;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav=findViewById(R.id.bottomNav);

        loadFragment(new HomeFragment());

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment fragment=null;

            if(item.getItemId()==R.id.home)
                fragment=new HomeFragment();

            else if(item.getItemId()==R.id.add){
                Intent intent = new Intent(this, AddProductActivity.class);
                startActivityForResult(intent, 100);}

            else if(item.getItemId()==R.id.favorites)
                fragment=new FavoritesFragment();

            else if(item.getItemId()==R.id.profile)
                fragment=new ProfileFragment();

            return loadFragment(fragment);
        });
    }

    private boolean loadFragment(Fragment fragment){

        if(fragment!=null){

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer,fragment)
                    .commit();

            return true;
        }

        return false;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            // 1. Extract data sent from AddProductActivity
            String name = data.getStringExtra("name");
            double price = data.getDoubleExtra("price", 0);
            String image = data.getStringExtra("image");

            // 2. Add it to the static list in HomeFragment
            HomeFragment.addProduct(new Product(name, price, image));

            // 3. Reload the fragment so the RecyclerView refreshes
            loadFragment(new HomeFragment());
        }
    }
    }
