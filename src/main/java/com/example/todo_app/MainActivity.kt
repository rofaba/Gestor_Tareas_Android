package com.example.todo_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todo_app.adapter.TareasAdapter // Import corregido
import com.example.todo_app.db.DBOpenHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBOpenHelper
    private lateinit var tareasAdapter: TareasAdapter // Nombre de clase corregido
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvNoTareas: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        dbHelper = DBOpenHelper(this)

        if (dbHelper.obtenerTareas().isEmpty()) {
            dbHelper.agregarTarea(Tarea(0, "Comprar leche", "Ir al supermercado a comprar leche deslactosada", "25/12/2024", 1, false))
            dbHelper.agregarTarea(Tarea(0, "Llamar al dentista", "Pedir cita para la revisión anual", "20/12/2024", 2, true))
            dbHelper.agregarTarea(Tarea(0, "Terminar el informe", "Redactar las conclusiones del informe trimestral", "22/12/2024", 1, false))
        }

        recyclerView = findViewById(R.id.recycler_tareas)
        tvNoTareas = findViewById(R.id.tv_no_tareas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        // Nombre de clase corregido en la inicialización
        tareasAdapter = TareasAdapter(emptyList())
        recyclerView.adapter = tareasAdapter

        val btnAddTarea = findViewById<FloatingActionButton>(R.id.btn_add_tarea)
        btnAddTarea.setOnClickListener {
            val intent = Intent(this, NuevaTarea::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }

    private fun actualizarLista() {
        val tareas = dbHelper.obtenerTareas()
        // Ahora el adaptador es el correcto y la función actualizarTareas funcionará
        tareasAdapter.actualizarTareas(tareas)

        if (tareas.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvNoTareas.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvNoTareas.visibility = View.GONE
        }
    }
}