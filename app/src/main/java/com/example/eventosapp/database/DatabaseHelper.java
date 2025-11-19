package com.example.eventosapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "eventos.db";
    private static final int DB_VERSION = 1;

    // Nombres de tablas
    public static final String TABLE_ESTADOS = "estados";
    public static final String TABLE_TAREAS = "tareas";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Tabla ESTADOS
        db.execSQL(
                "CREATE TABLE " + TABLE_ESTADOS + " (" +
                        "id_estado INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT NOT NULL)"
        );

        // Tabla TAREAS
        db.execSQL(
                "CREATE TABLE " + TABLE_TAREAS + " (" +
                        "id_tarea INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "titulo TEXT NOT NULL," +
                        "fecha TEXT NOT NULL," +
                        "hora TEXT NOT NULL," +
                        "descripcion TEXT NOT NULL," +
                        "lugar TEXT NOT NULL," +
                        "id_estado INTEGER NOT NULL," +
                        "FOREIGN KEY(id_estado) REFERENCES estados(id_estado))"
        );

        // Insertar estados iniciales
        db.execSQL("INSERT INTO estados(nombre) VALUES ('pendiente')");
        db.execSQL("INSERT INTO estados(nombre) VALUES ('en ejecución')");
        db.execSQL("INSERT INTO estados(nombre) VALUES ('realizado')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAREAS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ESTADOS);
        onCreate(db);
    }

    // ============================================================
    // 1. INSERTAR TAREA
    // ============================================================
    public boolean insertarTarea(String titulo, String fecha, String hora,
                                 String descripcion, String lugar, int idEstado) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("titulo", titulo);
        values.put("fecha", fecha);
        values.put("hora", hora);
        values.put("descripcion", descripcion);
        values.put("lugar", lugar);
        values.put("id_estado", idEstado);

        long resultado = db.insert(TABLE_TAREAS, null, values);

        return resultado != -1;
    }

    // ============================================================
    // 2. ACTUALIZAR ESTADO DE UNA TAREA
    // ============================================================
    public boolean actualizarEstado(int idTarea, int nuevoEstado) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_estado", nuevoEstado);

        int filas = db.update(TABLE_TAREAS, values, "id_tarea=?",
                new String[]{String.valueOf(idTarea)});

        return filas > 0;
    }

    // ============================================================
    // 3. OBTENER TAREAS POR ESTADO
    // ============================================================
    public Cursor obtenerTareasPorEstado(int idEstado) {

        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_TAREAS + " WHERE id_estado=?",
                new String[]{String.valueOf(idEstado)}
        );
    }

    // ============================================================
    // 4. OBTENER TODAS LAS TAREAS
    // ============================================================
    public Cursor obtenerTodasLasTareas() {

        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TAREAS, null);
    }

    // ============================================================
    // 5. OBTENER TODOS LOS ESTADOS (para Spinner)
    // ============================================================
    public Cursor obtenerEstados() {

        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_ESTADOS, null);
    }
}
