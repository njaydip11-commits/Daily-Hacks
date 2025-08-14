package com.naskar.routineapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RoutineDao {
    @Query("SELECT * FROM routine_items ORDER BY hour, minute")
    fun observeAll(): Flow<List<RoutineItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: RoutineItem): Long

    @Delete
    suspend fun delete(item: RoutineItem)

    @Query("SELECT * FROM routine_items")
    suspend fun getAllOnce(): List<RoutineItem>
}
