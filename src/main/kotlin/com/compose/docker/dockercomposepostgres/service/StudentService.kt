package com.compose.docker.dockercomposepostgres.service

import com.compose.docker.dockercomposepostgres.dto.RequestDto
import com.compose.docker.dockercomposepostgres.dto.ResponseDto
import com.compose.docker.dockercomposepostgres.entity.StudentEntity
import com.compose.docker.dockercomposepostgres.mapper.Mapper.toDto
import com.compose.docker.dockercomposepostgres.repository.StudentRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class StudentService(
    private val studentRepository: StudentRepository
) {
  fun  getAll(pageable: Pageable): Page<ResponseDto>{
      val students = studentRepository.findAll(pageable)
      return students.map {
          it.toDto()
      }
  }

    fun insertStudent(request: RequestDto): ResponseDto {
       var registeredStudent= studentRepository.findByEmail(request.email)
        if(registeredStudent==null){
            val newStudent= StudentEntity(
                name = request.name,
                email = request.email,
            )
           registeredStudent= studentRepository.save(newStudent)
        }
        else throw IllegalStateException("Student already exists by email: ${request.email}")
        return registeredStudent.toDto()
    }
}