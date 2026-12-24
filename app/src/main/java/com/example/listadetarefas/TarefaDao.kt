package com.example.listadetarefas

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TarefaDao {

    @Query("SELECT * FROM tarefas ORDER BY id")
    fun observarTodas(): Flow<List<Tarefa>>

    @Insert
    suspend fun inserir(tarefa: Tarefa)

    @Query("UPDATE tarefas SET concluida = NOT concluida WHERE id = :id")
    suspend fun alternarConcluida(id: Int)

    @Query("DELETE FROM tarefas WHERE id = :id")
    suspend fun remover(id: Int)
}