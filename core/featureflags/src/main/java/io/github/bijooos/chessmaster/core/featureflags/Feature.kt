package io.github.bijooos.chessmaster.core.featureflags

/**
 * Every switchable feature in the app. To add a feature, add an entry here;
 * its [key] is the switch name used in the online dashboard.
 */
enum class Feature(
    val key: String,
    val title: String,
    val summary: String,
    val defaultOn: Boolean,
    val showOnHome: Boolean = true,
) {
    PLAY_AI("play_ai", "Play the AI", "Full games against the computer, 10 levels.", true),
    ADAPTIVE_LEVEL("adaptive_level", "Adaptive level", "The AI adjusts to your results.", true, showOnHome = false),
    GAME_REVIEW("game_review", "Mistake review", "See your mistakes and the better move after each game.", true),
    MISTAKE_REPLAY("mistake_replay", "Mistake replay", "Positions you got wrong come back until you solve them.", true),
    PUZZLES("puzzles", "Puzzles", "Positions from real games, matched to your level.", true),
    LESSONS("lessons", "Basics lessons", "How pieces move, checkmate and simple tactics.", true),
    PROGRESS("progress", "Progress", "Your rating, streak and most repeated mistakes.", true),
}
