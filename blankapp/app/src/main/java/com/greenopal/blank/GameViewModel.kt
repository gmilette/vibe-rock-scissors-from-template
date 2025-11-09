package com.greenopal.blank

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor() : ViewModel() {

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    fun playRound(playerChoice: GameChoice) {
        if (_gameState.value.isPlaying) return

        viewModelScope.launch {
            _gameState.value = _gameState.value.copy(isPlaying = true)

            delay(300)

            val computerChoice = GameChoice.entries.random()

            val result = when {
                playerChoice == computerChoice -> GameResult.DRAW
                playerChoice.beats(computerChoice) -> GameResult.WIN
                else -> GameResult.LOSE
            }

            _gameState.value = _gameState.value.copy(
                playerChoice = playerChoice,
                computerChoice = computerChoice,
                result = result,
                playerScore = if (result == GameResult.WIN) _gameState.value.playerScore + 1 else _gameState.value.playerScore,
                computerScore = if (result == GameResult.LOSE) _gameState.value.computerScore + 1 else _gameState.value.computerScore,
                draws = if (result == GameResult.DRAW) _gameState.value.draws + 1 else _gameState.value.draws
            )

            delay(2000)

            _gameState.value = _gameState.value.copy(
                playerChoice = null,
                computerChoice = null,
                result = null,
                isPlaying = false
            )
        }
    }

    fun resetGame() {
        _gameState.value = GameState()
    }
}
