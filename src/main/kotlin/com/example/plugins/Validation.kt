package com.example.plugins

import com.example.models.User
import io.ktor.server.plugins.BadRequestException

fun User.validateUser():User{
    if (this.name.isBlank()){
        throw BadRequestException("Name cannot be empty");
    }
    if(!this.email.contains('@')){
        throw BadRequestException("Invalid email");
    }
    return this;
}