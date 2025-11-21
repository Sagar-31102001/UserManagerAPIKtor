package com.example.service_impl

import com.example.models.User
import com.example.repository.UserRepository
import com.example.service.UserService

class UserServiceImpl(private val repo: UserRepository) : UserService {

    override fun getUsers(): List<User> {
        return  repo.getAllUsers();
    }

    override fun getUser(id: Int): User? {
        return repo.getUserById(id);
    }

    override fun createUser(user: User): User {
        return repo.adduser(user);
    }

    override fun updateUser(id: Int, user: User): User? {
        return repo.updateUser(id,user);
    }

    override fun deleteUser(id: Int): Boolean {
        return repo.deleteUser(id);
    }

}