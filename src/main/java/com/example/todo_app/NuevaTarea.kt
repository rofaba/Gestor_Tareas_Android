package com.example.todo_app

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.todo_app.db.DBOpenHelper
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.Calendar

class NuevaTarea : AppCompatActivity() {

    private lateinit var dbHelper: DBOpenHelper
    private lateinit var tilTitulo: TextInputLayout
    private lateinit var etTitulo: TextInputEditText
    private lateinit var etDescripcion: TextInputEditText
    private lateinit var etFecha: TextInputEditText
    private lateinit var spinnerPrioridad: Spinner
    private lateinit var checkboxCompletada: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nueva_tarea)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 1. Inicializar el DBOpenHelper
        dbHelper = DBOpenHelper(this)

        // 2. Obtener referencias a las vistas
        tilTitulo = findViewById(R.id.til_titulo)
        etTitulo = findViewById(R.id.et_titulo)
        etDescripcion = findViewById(R.id.et_descripcion)
        etFecha = findViewById(R.id.et_fecha)
        spinnerPrioridad = findViewById(R.id.spinner_prioridad)
        checkboxCompletada = findViewById(R.id.checkbox_completada)
        val btnGuardar = findViewById<Button>(R.id.btn_guardar)

        // Configurar el DatePickerDialog
        etFecha.setOnClickListener {
            showDatePickerDialog()
        }

        // Configurar el Spinner de prioridad
        val prioridades = arrayOf("Alta", "Media", "Baja")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, prioridades)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPrioridad.adapter = adapter

        // 3. Configurar el OnClickListener del botón Guardar
        btnGuardar.setOnClickListener {
            guardarTarea()
        }
    }

    private fun guardarTarea() {
        val titulo = etTitulo.text.toString().trim()
        val descripcion = etDescripcion.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val completada = checkboxCompletada.isChecked

        // Validación básica: el título no puede estar vacío
        if (titulo.isEmpty()) {
            tilTitulo.error = "El título no puede estar vacío"
            return
        } else {
            tilTitulo.error = null
        }

        // Convertir la prioridad de String a Int
        val prioridadSeleccionada = spinnerPrioridad.selectedItem.toString()
        val prioridad = when (prioridadSeleccionada) {
            "Alta" -> 1
            "Media" -> 2
            "Baja" -> 3
            else -> 2 // Valor por defecto
        }

        // Crear el objeto Tarea (el ID es 0 porque es autoincremental)
        val nuevaTarea = Tarea(0, titulo, descripcion, fecha, prioridad, completada)

        // Guardar en la base de datos
        val id = dbHelper.agregarTarea(nuevaTarea)

        if (id > -1) {
            Toast.makeText(this, "Tarea guardada exitosamente", Toast.LENGTH_SHORT).show()
            finish() // Cerrar la actividad y volver a MainActivity
        } else {
            Toast.makeText(this, "Error al guardar la tarea", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, {
            _, selectedYear, selectedMonth, selectedDay ->
            val fechaSeleccionada = "$selectedDay/${selectedMonth + 1}/$selectedYear"
            etFecha.setText(fechaSeleccionada)
        }, year, month, day)

        datePickerDialog.show()
    }
}