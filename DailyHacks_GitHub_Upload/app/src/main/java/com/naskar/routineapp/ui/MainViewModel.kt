package com.naskar.routineapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.naskar.routineapp.data.AppDatabase
import com.naskar.routineapp.data.RoutineItem
import com.naskar.routineapp.alarm.AlarmScheduler
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(app: Application): AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).routineDao()
    val items = dao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun add(title:String, hour:Int, minute:Int) {
        viewModelScope.launch {
            val id = dao.insert(RoutineItem(title=title, hour=hour, minute=minute)).toInt()
            val stored = RoutineItem(id=id, title=title, hour=hour, minute=minute)
            AlarmScheduler.schedule(app, stored)
        }
    }
    fun delete(item:RoutineItem) {
        viewModelScope.launch { dao.delete(item); AlarmScheduler.cancel(getApplication(), item) }
    }
}
