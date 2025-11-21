package com.example.routes.v1

import com.example.models.User
import com.example.plugins.validateUser
import com.example.service.UserService
import io.ktor.http.*
import io.ktor.server.application.*          // ✔ Required for 'call'
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutesV1(userServiceImpl: UserService){
    route("/v1/users"){

        get{
           if(userServiceImpl.getUsers().isNotEmpty()){
                call.respond(HttpStatusCode.OK,userServiceImpl.getUsers());
           }else{
               call.respond(HttpStatusCode.OK,"Users Not Available");
           }
        }

        get("/{id}"){
            val id:Int=call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest,"Wrong Id");
            val user=userServiceImpl.getUser(id) ?: return@get call.respond(HttpStatusCode.NotFound,"User Not Found")
            call.respond(HttpStatusCode.OK,user);
        }

        post{
            val user = call.receive<User>().validateUser() // We are adding a new function to the User class.
            val newUser = userServiceImpl.createUser(user)
            call.respond(HttpStatusCode.Created, newUser)
        }

        put("/{id}"){
            val id: Int=call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest,"Wrong Id");
            val user=call.receive<User>().validateUser();
            val updated=userServiceImpl.updateUser(id,user) ?: return@put call.respond(HttpStatusCode.NotFound,"User Not Found")
            call.respond(updated);
        }

        delete("/{id}") {
            val id: Int=call.parameters["id"]?.toIntOrNull() ?:return@delete call.respond(HttpStatusCode.BadRequest,"Wrong Id");

            val deleteBool=userServiceImpl.deleteUser(id);

            if(!deleteBool) call.respond(HttpStatusCode.NotFound,"User Not Exist") else call.respond(HttpStatusCode.OK,"Remove Successfully")
        }
    }
}