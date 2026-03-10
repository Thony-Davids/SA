package com.example.minimalisticdesign;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class AddProductActivity extends AppCompatActivity {

    EditText productNameInput, productPriceInput;
    ImageView productImage;
    Button addProductBtn, selectImageBtn;

    Uri selectedImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        productNameInput = findViewById(R.id.productNameInput);
        productPriceInput = findViewById(R.id.productPriceInput);
        productImage = findViewById(R.id.productImage);
        addProductBtn = findViewById(R.id.addProductBtn);
        selectImageBtn = findViewById(R.id.selectImageBtn);

        selectImageBtn.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");

            startActivityForResult(intent,100);
        });

        addProductBtn.setOnClickListener(v -> {

            String name = productNameInput.getText().toString();
            double price = Double.parseDouble(productPriceInput.getText().toString());

            Intent resultIntent = new Intent();

            resultIntent.putExtra("name",name);
            resultIntent.putExtra("price",price);

            if(selectedImageUri!=null){
                resultIntent.putExtra("image",selectedImageUri.toString());
            }

            setResult(RESULT_OK,resultIntent);
            finish();
        });
    }

    @Override
    protected void onActivityResult(int requestCode,int resultCode,Intent data){

        super.onActivityResult(requestCode,resultCode,data);

        if(resultCode==RESULT_OK && requestCode==100){

            selectedImageUri=data.getData();
            productImage.setImageURI(selectedImageUri);
        }
    }
}
