package edu.pe.tecsup.Santos.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import edu.pe.tecsup.Santos.data.db.AppDatabase
import edu.pe.tecsup.Santos.data.model.Instructor
import edu.pe.tecsup.Santos.repository.InstructorRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application): AndroidViewModel(application) {

    private val repository: InstructorRepository

    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double){
        Log.d("InstructorViewModel", "Intentando insertar instructor: $apellido, $nombre, $horas, $pagoHora")
        
        val inst = Instructor(
            apellido = apellido,
            nombre = nombre,
            horasDictadas = horas,
            pagoPorHora = pagoHora
        )

        viewModelScope.launch {
            try {
                val result = repository.insert(inst)
                Log.d("InstructorViewModel", "Instructor insertado con ID: $result")
            } catch (e: Exception) {
                Log.e("InstructorViewModel", "Error al insertar instructor", e)
            }
        }
    }

    fun deleteInstructor(instructor: Instructor) {
        viewModelScope.launch {
            repository.delete(instructor)
        }
    }

}