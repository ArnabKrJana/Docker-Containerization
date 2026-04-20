package com.compose.docker.dockercomposepostgres.service

import com.compose.docker.dockercomposepostgres.dto.ResponseDto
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
}