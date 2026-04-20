package com.compose.docker.dockercomposepostgres.controller

import com.compose.docker.dockercomposepostgres.dto.ResponseDto
import com.compose.docker.dockercomposepostgres.service.StudentService
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/")
class StudentController(
    private val service: StudentService
) {

    @GetMapping
    fun getAllStudents(
        @PageableDefault(
            size = 5
        ) pageable: Pageable
    ): ResponseEntity<Page<ResponseDto>> {
        val students = service.getAll(pageable)
        return ResponseEntity.ok(students)
    }
}