package com.compose.docker.dockercomposepostgres.mapper

import com.compose.docker.dockercomposepostgres.dto.ResponseDto
import com.compose.docker.dockercomposepostgres.entity.StudentEntity

data object Mapper {
    fun StudentEntity.toDto(): ResponseDto =
        ResponseDto(
            id = this.id,
            name = this.name,
            email = this.email
        )
}