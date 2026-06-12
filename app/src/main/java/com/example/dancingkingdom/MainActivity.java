package com.example.dancingkingdom;


import android.os.Bundle;
import android.widget.EditText;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText buscador;
    GridView obras_encontradas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buscador = findViewById(R.id.buscador);
        obras_encontradas = findViewById(R.id.obras_encontradas);
        ArrayList<Integer> imagenes = new ArrayList<>();
        ArrayList<String> nombres = new ArrayList<>();
        imagenes.add(R.drawable.mamma_mia);
        nombres.add("Mamma Mia");
        ObraAdapter adapter = new ObraAdapter(this, imagenes, nombres);
        obras_encontradas.setAdapter(adapter);
    }
}
