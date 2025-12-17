package com.example.todo_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todo_app.db.DBOpenHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBOpenHelper
    private lateinit var tareaAdapter: TareaAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvNoTareas: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // 1. Inicializar el DBOpenHelper
        dbHelper = DBOpenHelper(this)

        // 2. Añadir datos de ejemplo si la BD está vacía
        if (dbHelper.obtenerTareas().isEmpty()) {
            // El ID se pasa como 0 porque la base de datos lo generará automáticamente (AUTOINCREMENT)
            dbHelper.agregarTarea(Tarea(0, "Comprar leche", "Ir al supermercado a comprar leche deslactosada", "25/12/2024", 1, false))
            dbHelper.agregarTarea(Tarea(0, "Llamar al dentista", "Pedir cita para la revisión anual", "20/12/2024", 2, true))
            dbHelper.agregarTarea(Tarea(0, "Terminar el informe", "Redactar las conclusiones del informe trimestral", "22/12/2024", 1, false))
        }

        recyclerView = findViewById(R.id.recycler_tareas)
        tvNoTareas = findViewById(R.id.tv_no_tareas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        // Inicializamos el adapter con una lista vacía. Se llenará en onResume.
        tareaAdapter = TareaAdapter(emptyList())
        recyclerView.adapter = tareaAdapter

        val btnAddTarea = findViewById<FloatingActionButton>(R.id.btn_add_tarea)
        btnAddTarea.setOnClickListener {
            val intent = Intent(this, NuevaTarea::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Cada vez que la actividad vuelve a primer plano, actualizamos la lista
        actualizarLista()
    }

    private fun actualizarLista() {
        // Obtenemos la lista de tareas fresca desde la base de datos
        val tareas = dbHelper.obtenerTareas()
        // Actualizamos el adaptador con las nuevas tareas
        tareaAdapter.actualizarTareas(tareas)

        // Mostramos u ocultamos el mensaje de "No hay tareas" según si la lista está vacía
        if (tareas.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvNoTareas.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvNoTareas.visibility = View.GONE
        }
    }
}