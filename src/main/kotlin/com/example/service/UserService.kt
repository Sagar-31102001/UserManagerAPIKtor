package com.example.service

import com.example.models.User

interface UserService {

    fun getUsers(): List<User>;

    fun getUser(id: Int):User?;

    fun createUser(user: User): User;

    fun updateUser(id:Int,user: User):User?;

    fun deleteUser(id: Int):Boolean;
}