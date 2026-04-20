package com.compose.docker.dockercomposepostgres.repository

import com.compose.docker.dockercomposepostgres.entity.StudentEntity
import org.springframework.data.jpa.repository.JpaRepository

interface StudentRepository : JpaRepository<StudentEntity, Long> {
    fun findByEmail(email: String): StudentEntity?
}