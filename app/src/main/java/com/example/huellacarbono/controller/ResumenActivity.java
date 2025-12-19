package com.example.huellacarbono.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.huellacarbono.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ResumenActivity extends AppCompatActivity {

    private TextView tvResumen;
    private Manager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen);

        tvResumen = findViewById(R.id.tv_resumen_diario);
        manager = new Manager(this);


        String fechaHoy = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());


        double totalDiario = manager.getTotalDiario(fechaHoy);
        double totalSemanal = manager.getTotalSemanal();


        String textoResumen =
                "Hoy (" + fechaHoy + "):\n" +
                String.format("%.2f", totalDiario) + " kg de CO₂\n\n" +
                "Últimos 7 días:\n" +
                String.format("%.2f", totalSemanal) + " kg de CO₂\n\n";

        tvResumen.setText(textoResumen);
    }
}