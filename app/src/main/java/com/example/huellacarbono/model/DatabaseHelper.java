package com.example.huellacarbono.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "huella_carbono.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "actividad_carbono";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tipoActividad TEXT, " +
                "cantidad REAL, " +
                "emisionesCO2 REAL, " +
                "fecha TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }


    public void insertar(ActividadCarbono actividad) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tipoActividad", actividad.getTipoActividad());
        values.put("cantidad", actividad.getCantidad());
        values.put("emisionesCO2", actividad.getEmisionesCO2());
        values.put("fecha", actividad.getFecha());
        db.insert(TABLE, null, values);
        db.close();
    }


    public List<ActividadCarbono> consultarTodas() {
        List<ActividadCarbono> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE + " ORDER BY fecha DESC", null);
        if (cursor.moveToFirst()) {
            do {
                ActividadCarbono a = new ActividadCarbono(
                        cursor.getString(cursor.getColumnIndexOrThrow("tipoActividad")),
                        cursor.getDouble(cursor.getColumnIndexOrThrow("cantidad")),
                        cursor.getString(cursor.getColumnIndexOrThrow("fecha"))
                );
                a.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                a.setEmisionesCO2(cursor.getDouble(cursor.getColumnIndexOrThrow("emisionesCO2")));
                lista.add(a);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }


    public void eliminar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }


    public double getTotalDiario(String fecha) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(emisionesCO2) FROM " + TABLE + " WHERE fecha = ?", new String[]{fecha});
        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public double getTotalSemanal() {
        SQLiteDatabase db = this.getReadableDatabase();


        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.add(java.util.Calendar.DAY_OF_YEAR, -6);  // 7 días incluyendo hoy
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
        String fechaInicio = sdf.format(calendar.getTime());
        String fechaHoy = sdf.format(new java.util.Date());


        Cursor cursor = db.rawQuery(
                "SELECT SUM(emisionesCO2) FROM " + TABLE +
                        " WHERE fecha BETWEEN ? AND ?",
                new String[]{fechaInicio, fechaHoy}
        );

        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

}