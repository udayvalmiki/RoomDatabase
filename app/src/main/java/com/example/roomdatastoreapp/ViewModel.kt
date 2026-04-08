package com.example.roomdatastoreapp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class MainViewModel(private val repo: Repository):ViewModel(){
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users
    val nameFlow = repo.getName
    fun addUser(name: String){
        viewModelScope.launch{
            repo.addUser(name)
            loadUsers()
        }
    }
    fun loadUsers(){
        viewModelScope.launch{
            _users.value = repo.getUsers()
        }
    }
    fun saveName(name: String){
        viewModelScope.launch{
            repo.saveName(name)
        }
    }
}