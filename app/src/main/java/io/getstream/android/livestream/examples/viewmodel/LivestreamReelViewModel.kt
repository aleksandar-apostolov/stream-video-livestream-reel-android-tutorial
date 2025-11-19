package io.getstream.android.livestream.examples.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LivestreamReelViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LivestreamReelUiState())
    val uiState: StateFlow<LivestreamReelUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = LivestreamReelUiState(calls = LivestreamReelPreviewData.calls)
    }

    fun onJoinCall(callId: String) {
        _uiState.update { current ->
            current.copy(lastRequestedCallId = callId)
        }
    }
}

@Immutable
data class LivestreamReelUiState(
    val calls: List<LivestreamCall> = emptyList(),
    val lastRequestedCallId: String? = null,
)

@Immutable
data class LivestreamCall(
    val id: String,
    val title: String,
    val hostName: String,
    val category: String,
    val viewerCount: Int,
    val description: String,
    val tags: List<String>,
    val accentColorStart: Long,
    val accentColorEnd: Long,
)

object LivestreamReelPreviewData {
    val calls: List<LivestreamCall> = listOf(
        LivestreamCall(
            id = "tech-ama",
            title = "Compose Multiplatform AMA",
            hostName = "Nora Williams",
            category = "Technology",
            viewerCount = 1842,
            description = "Live coding and Q&A focused on Compose Multiplatform best practices.",
            tags = listOf("Live", "Q&A", "Compose"),
            accentColorStart = 0xFF0F2027,
            accentColorEnd = 0xFF203A43,
        ),
        LivestreamCall(
            id = "studio-session",
            title = "Weekend Lo-Fi Session",
            hostName = "DJ Orbit",
            category = "Music",
            viewerCount = 5237,
            description = "Analog synths, vinyl scratches, and a cozy vibe straight from the studio.",
            tags = listOf("Music", "Chill", "Live"),
            accentColorStart = 0xFF41295A,
            accentColorEnd = 0xFF2F0743,
        ),
        LivestreamCall(
            id = "fitness-labs",
            title = "Cardio & Core Express",
            hostName = "Maya Chen",
            category = "Fitness",
            viewerCount = 968,
            description = "20-minute guided cardio flow you can do anywhere. No gear needed.",
            tags = listOf("Workout", "Cardio", "Live"),
            accentColorStart = 0xFF1D4350,
            accentColorEnd = 0xFFA43931,
        ),
    )
}
