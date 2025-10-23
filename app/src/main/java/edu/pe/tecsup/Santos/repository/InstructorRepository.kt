package edu.pe.tecsup.Santos.repository

import edu.pe.tecsup.Santos.data.dao.InstructorDao
import edu.pe.tecsup.Santos.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {
    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }
    
    suspend fun delete(instructor: Instructor) {
        dao.delete(instructor)
    }
    
    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()
}