package com.example.repository

import com.example.models.User

class UserRepository {

    private val users=mutableListOf<User>(); // In-Memory Storage

    // Auto Updated I'd
    private var nextId=1;

    // fetch all users
    fun getAllUsers(): List<User> {
        return users;
    }

    // fetch specific user
    fun getUserById(id: Int): User?{
        val user=users.find { it.id==id }
        return if(user!=null){
             user;
        }else{
            null;
        }
    }

    // add User
    fun adduser(user:User):User{
       val newUser=user.copy(id=nextId++);
        users.add(newUser);
        return newUser;
    }

    // update user
    fun updateUser(id: Int, user:User):User?{
        // check user available or not
        val existingUser=getUserById(id);
        // then update the data
        if(existingUser!=null){
            existingUser.name=user.name;
            existingUser.email=user.email;
            return  existingUser;
        }else{
            return  existingUser;
        }
    }

    // delete user
    fun deleteUser(id: Int): Boolean{
        return users.removeIf {
            it.id==id
        }
    }
}