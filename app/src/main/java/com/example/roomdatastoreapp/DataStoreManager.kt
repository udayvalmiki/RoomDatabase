package com.example.roomdatastoreapp
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
val Context.dataStore by preferencesDataStore(name = "settings")
class DataStoreManager(private val context: Context){
    companion object{
        val USER_NAME = stringPreferencesKey("user_name")
    }
    suspend fun saveName(name: String){
        context.dataStore.edit{
            it[USER_NAME] = name
        }
    }
    val getName: Flow<String> = context.dataStore.data.map{
        it[USER_NAME] ?: "No Name"
    }
}