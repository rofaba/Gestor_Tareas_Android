package com.example.todo_app.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.todo_app.Tarea

class DBOpenHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "TareasDatabase.db"
        private const val TABLE_TAREAS = "tareas"
        private const val KEY_ID = "id"
        private const val KEY_NOMBRE = "nombre"
        private const val KEY_DESCRIPCION = "descripcion"
        private const val KEY_FECHA = "fecha"
        private const val KEY_PRIORIDAD = "prioridad"
        private const val KEY_COMPLETADA = "completada"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE " + TABLE_TAREAS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NOMBRE + " TEXT,"
                + KEY_DESCRIPCION + " TEXT,"
                + KEY_FECHA + " TEXT,"
                + KEY_PRIORIDAD + " INTEGER,"
                + KEY_COMPLETADA + " INTEGER)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_TAREAS")
        onCreate(db)
    }

    fun agregarTarea(tarea: Tarea): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(KEY_NOMBRE, tarea.nombre)
        contentValues.put(KEY_DESCRIPCION, tarea.descripcion)
        contentValues.put(KEY_FECHA, tarea.fecha)
        contentValues.put(KEY_PRIORIDAD, tarea.prioridad)
        contentValues.put(KEY_COMPLETADA, if (tarea.completada) 1 else 0)
        val success = db.insert(TABLE_TAREAS, null, contentValues)
        db.close()
        return success
    }

    fun obtenerTareas(): List<Tarea> {
        val tareasList = ArrayList<Tarea>()
        val selectQuery = "SELECT  * FROM $TABLE_TAREAS"
        val db = this.readableDatabase
        var cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val tarea = Tarea(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow(KEY_NOMBRE)),
                    descripcion = cursor.getString(cursor.getColumnIndexOrThrow(KEY_DESCRIPCION)),
                    fecha = cursor.getString(cursor.getColumnIndexOrThrow(KEY_FECHA)),
                    prioridad = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_PRIORIDAD)),
                    completada = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_COMPLETADA)) == 1
                )
                tareasList.add(tarea)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return tareasList
    }

    fun actualizarTarea(tarea: Tarea): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(KEY_NOMBRE, tarea.nombre)
        contentValues.put(KEY_DESCRIPCION, tarea.descripcion)
        contentValues.put(KEY_FECHA, tarea.fecha)
        contentValues.put(KEY_PRIORIDAD, tarea.prioridad)
        contentValues.put(KEY_COMPLETADA, if (tarea.completada) 1 else 0)

        val success = db.update(TABLE_TAREAS, contentValues, "$KEY_ID = ?", arrayOf(tarea.id.toString()))
        db.close()
        return success
    }

    fun eliminarTarea(tarea: Tarea): Int {
        val db = this.writableDatabase
        val success = db.delete(TABLE_TAREAS, "$KEY_ID = ?", arrayOf(tarea.id.toString()))
        db.close()
        return success
    }
}