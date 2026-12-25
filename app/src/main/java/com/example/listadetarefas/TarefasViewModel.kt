package com.example.listadetarefas

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


data class TarefasUiState(
    val tarefas: List<Tarefa> = emptyList(),
    val filtro: Filtro = Filtro.TODAS
)

enum class Filtro {TODAS, PENDENTES, CONCLUIDAS}

class TarefasViewModel(application: Application) : AndroidViewModel(application){

    private val dao = AppDatabase.obter(application).tarefaDao()

    var uiState by mutableStateOf(TarefasUiState())
        private set //private set significa: qualquer um pode ler tarefas, mas só o ViewModel pode alterar.

    init {
        viewModelScope.launch {
            dao.observarTodas().collect { lista ->
                uiState = uiState.copy(tarefas = lista)
            }
        }
    }

    fun adicionar(titulo: String){
        if (titulo.isBlank()) return
        viewModelScope.launch {
            dao.inserir(Tarefa(titulo = titulo))
        }
    }

    fun alternarConcluida(id: Int){
        viewModelScope.launch {
            dao.alternarConcluida(id)
        }
    }

    fun remover(id: Int){
        viewModelScope.launch {
            dao.remover(id)
        }
    }

    fun mudarFiltro(novo: Filtro){
        uiState = uiState.copy(
            filtro = novo
        )
    }
}