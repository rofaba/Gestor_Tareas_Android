package com.example.todo_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TareaAdapter(private val tareas: List<Tarea>) : RecyclerView.Adapter<TareaAdapter.TareaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.bind(tarea)
    }

    override fun getItemCount(): Int {
        return tareas.size
    }

    class TareaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nombre: TextView = itemView.findViewById(R.id.tv_nombre_tarea)

        //private val descripcion: TextView = itemView.findViewById(R.id.tv_descripcion_tarea)
        private val fecha: TextView = itemView.findViewById(R.id.tv_fecha)
        //private val prioridad: TextView = itemView.findViewById(R.id.tv_prioridad)
        private val completada: CheckBox = itemView.findViewById(R.id.cb_completada)

        fun bind(tarea: Tarea) {
            nombre.text = tarea.nombre
            //descripcion.text = tarea.descripcion
            fecha.text = tarea.fecha
            //prioridad.text = tarea.prioridad.toString()
            completada.isChecked = tarea.completada
        }
    }
    fun actualizarTareas(tareas: List<Tarea>) {

    }

}
