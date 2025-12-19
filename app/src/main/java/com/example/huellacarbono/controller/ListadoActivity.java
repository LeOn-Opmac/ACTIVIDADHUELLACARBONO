package com.example.huellacarbono.controller;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.huellacarbono.R;

public class ListadoActivity extends AppCompatActivity {

    private ListView lvActividades;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado);

        lvActividades = findViewById(R.id.lv_actividades);
        manager = new Manager(this);

        manager.cargarListadoConBoton(lvActividades);
    }


    @Override
    protected void onResume() {
        super.onResume();
        manager.cargarListadoConBoton(lvActividades);
    }
}