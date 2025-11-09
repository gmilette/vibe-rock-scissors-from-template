package com.greenopal.blank

enum class GameChoice(val emoji: String, val displayName: String) {
    ROCK("🪨", "Rock"),
    PAPER("📄", "Paper"),
    SCISSORS("✂️", "Scissors");

    fun beats(other: GameChoice): Boolean {
        return when (this) {
            ROCK -> other == SCISSORS
            PAPER -> other == ROCK
            SCISSORS -> other == PAPER
        }
    }
}
