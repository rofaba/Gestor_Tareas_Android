package com.example.todo_app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todo_app.R
import com.example.todo_app.Tarea

class TareasAdapter(private var tareas: List<Tarea>) :
    RecyclerView.Adapter<TareasAdapter.TareaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.bind(tarea)
    }

    override fun getItemCount() = tareas.size

    class TareaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val nombreTarea: TextView = view.findViewById(R.id.tv_nombre_tarea)
        //private val descripcionTarea: TextView = view.findViewById(R.id.tv_descripcion_tarea)
        private val fecha: TextView = view.findViewById(R.id.tv_fecha)
        private val prioridad: TextView = view.findViewById(R.id.tv_prioridad)
        private val completada: CheckBox = view.findViewById(R.id.cb_completada)

        fun bind(tarea: Tarea) {
            nombreTarea.text = tarea.nombre
            //descripcionTarea.text = tarea.descripcion
            fecha.text = tarea.fecha
            prioridad.text = tarea.prioridad.toString()
            completada.isChecked = tarea.completada
        }
    }

    // Actualizar tarea
    fun actualizarTareas(nuevasTareas: List<Tarea>) {
        this.tareas = nuevasTareas
        notifyDataSetChanged()
    }


}