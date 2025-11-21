package com.example.plugins

import com.example.repository.UserRepository
import com.example.routes.v1.userRoutesV1
import com.example.service.UserService
import com.example.service_impl.UserServiceImpl
import io.ktor.server.application.Application
import io.ktor.server.routing.routing

fun Application.userRouting(){

    val userRepo= UserRepository();

    // Here achieve the loosely coupling
    val userService: UserService = UserServiceImpl(userRepo)

    routing {
        userRoutesV1(userService);
    }
}