package com.example.huellacarbono.controller;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.example.huellacarbono.R;
import com.example.huellacarbono.model.ActividadCarbono;
import com.example.huellacarbono.model.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class Manager {
    private DatabaseHelper dbHelper;
    private List<ActividadCarbono> listaActividades;
    private Context context;

    public Manager(Context context) {
        this.context = context;
        this.dbHelper = new DatabaseHelper(context);
        this.listaActividades = new ArrayList<>();
    }


    public void insertar(ActividadCarbono actividad) {
        dbHelper.insertar(actividad);
    }


    public void cargarListadoConBoton(ListView listView) {
        listaActividades = dbHelper.consultarTodas();

        List<String> resumenes = new ArrayList<>();
        for (ActividadCarbono a : listaActividades) {
            resumenes.add(a.getResumen());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context, R.layout.item_actividad, R.id.tv_resumen, resumenes) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                Button btnEliminar = view.findViewById(R.id.btn_eliminar);
                btnEliminar.setOnClickListener(v -> {
                    ActividadCarbono actividad = listaActividades.get(position);
                    dbHelper.eliminar(actividad.getId());
                    Toast.makeText(context, "Actividad eliminada", Toast.LENGTH_SHORT).show();
                    cargarListadoConBoton(listView);
                });

                return view;
            }
        };

        listView.setAdapter(adapter);
    }


    public double getTotalDiario(String fecha) {
        return dbHelper.getTotalDiario(fecha);
    }


    public double getTotalSemanal() {
        return dbHelper.getTotalSemanal();
    }
}