package com.example.roomdatastoreapp
class Repository(private val userDao: UserDao,private val dataStoreManager:DataStoreManager){
    suspend fun addUser(name: String){
        userDao.insert(User(name = name))
    }
    suspend fun getUsers(): List<User>{
        return userDao.getAllUsers()
    }
    suspend fun saveName(name: String){
        dataStoreManager.saveName(name)
    }
    val getName = dataStoreManager.getName
}
