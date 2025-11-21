package com.example.routes.v2

import com.example.models.User
import com.example.service.UserService
import com.example.plugins.validateUser
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutesV2(userServiceImpl: UserService) {
    route("/v2/users") {

        get {
            val users = userServiceImpl.getUsers().map { it.copy(name = it.name.uppercase()) }
            call.respond(users)
        }

        get("{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest)

            val user = userServiceImpl.getUser(id)?.let {
                it.copy(name = it.name.uppercase())
            } ?: return@get call.respond(HttpStatusCode.NotFound)

            call.respond(user)
        }
        post {
            val user = call.receive<User>().validateUser()
            val newUser = userServiceImpl.createUser(user)
            call.respond(HttpStatusCode.Created, newUser)
        }

        put("{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
            val user = call.receive<User>().validateUser()
            val updated = userServiceImpl.updateUser(id, user)?.copy(name = user.name.uppercase())
                ?: return@put call.respond(HttpStatusCode.NotFound)
            call.respond(updated)
        }

        delete("{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            val deleted = userServiceImpl.deleteUser(id)
            if (!deleted) call.respond(HttpStatusCode.NotFound) else call.respond(HttpStatusCode.OK)
        }
    }
}
