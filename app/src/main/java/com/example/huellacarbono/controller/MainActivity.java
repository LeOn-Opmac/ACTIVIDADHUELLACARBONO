package com.example.huellacarbono.controller;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.huellacarbono.R;
import com.example.huellacarbono.model.ActividadCarbono;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etCantidad, etFecha;
    private Spinner spTipo;
    private Button btnRegistrar, btnListado, btnResumen;
    private Manager manager;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        spTipo = findViewById(R.id.sp_tipo);
        etCantidad = findViewById(R.id.et_cantidad);
        etFecha = findViewById(R.id.et_fecha);
        btnRegistrar = findViewById(R.id.btn_registrar);
        btnListado = findViewById(R.id.btn_listado);
        btnResumen = findViewById(R.id.btn_resumen);


        manager = new Manager(this);
        mediaPlayer = MediaPlayer.create(this, R.raw.confirmacion);


        String fechaActual = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        etFecha.setText(fechaActual);


        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarActividad();
            }
        });


        btnListado.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ListadoActivity.class)));
        btnResumen.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ResumenActivity.class)));
    }

    private void registrarActividad() {
        String tipo = spTipo.getSelectedItem().toString().toLowerCase(); // transporte, energía, alimentación
        String cantidadStr = etCantidad.getText().toString().trim();
        String fecha = etFecha.getText().toString().trim();

        if (cantidadStr.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa una cantidad", Toast.LENGTH_SHORT).show();
            return;
        }

        if (fecha.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa una fecha", Toast.LENGTH_SHORT).show();
            return;
        }

        double cantidad = Double.parseDouble(cantidadStr);


        ActividadCarbono actividad = new ActividadCarbono(tipo, cantidad, fecha);


        manager.insertar(actividad);


        Toast.makeText(this, "Registrado:\n" + actividad.getResumen(), Toast.LENGTH_LONG).show();
        mediaPlayer.start();


        etCantidad.setText("");
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}