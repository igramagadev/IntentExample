package com.example.myapplication;

import static androidx.core.content.PackageManagerCompat.LOG_TAG;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    @SuppressLint({"SetTextI18n", "RestrictedApi"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.list);
        ListView listView = findViewById(R.id.list_itm);
        String[] items = {"Яблоко", "Банан", "Апельсин", "Груша"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent,view,position,id) -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("selected_item", items[position]);
            setResult(RESULT_OK, resultIntent);
            finish();
        });

        @SuppressLint({"MissingInflatedId", "LocalSuppress"})  Button cancelButton = findViewById(R.id.btn_cancel);
        cancelButton.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
            Log.wtf(LOG_TAG, "вывывы");

        });

    }
}