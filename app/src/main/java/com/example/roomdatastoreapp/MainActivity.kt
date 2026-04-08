package com.example.roomdatastoreapp
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.roomdatastoreapp.databinding.ActivityMainBinding
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
class MainActivity : AppCompatActivity(){
    private lateinit var binding: ActivityMainBinding
    private val db by lazy{
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "mydb"
        ).build()
    }
    private val viewModel: MainViewModel by viewModels{
        MainViewModelFactory(
            Repository(
                db.userDao(),
                DataStoreManager(this)
            )
        )
    }
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnAdd.setOnClickListener{
            val name=binding.etName.text.toString()
            viewModel.addUser(name)
        }
        binding.btnSave.setOnClickListener{
            val name = binding.etName.text.toString()
            viewModel.saveName(name)
        }
        viewModel.loadUsers()
        MainScope().launch{
            viewModel.users.collect{
                binding.tvUsers.text = it.joinToString("\n") { user ->
                    user.name
                }
            }
        }
        MainScope().launch{
            viewModel.nameFlow.collect{
                binding.tvStoredName.text = "Saved Name: $it"
            }
        }
    }
}