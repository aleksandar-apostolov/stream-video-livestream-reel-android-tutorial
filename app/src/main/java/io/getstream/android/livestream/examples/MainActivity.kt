package io.getstream.android.livestream.examples

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import io.getstream.android.livestream.examples.ui.LivestreamReelScreen
import io.getstream.android.livestream.examples.ui.theme.LivestreamReelTheme
import io.getstream.video.android.core.Call
import io.getstream.video.android.core.StreamVideo
import io.getstream.video.android.core.StreamVideoBuilder
import io.getstream.video.android.model.StreamCallId
import io.getstream.video.android.model.User

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val apiKey = "API_KEY"
        val user = User(
            id = "USER_ID",
            name = "User Name",
            image = "https://getstream.io/random_png",
        )
        val token = "TOKEN_FOR_USER"
        StreamVideoBuilder(
            context = this,
            apiKey = apiKey,
            user = user,
            token = token,
            callUpdatesAfterLeave = false,
        ).build()

        val cids = cids()

        enableEdgeToEdge()
        setContent {
            LivestreamReelTheme {
                LivestreamReelScreen(modifier = Modifier.fillMaxSize(), cids = cids)
            }
        }
    }

    private fun cids() : List<StreamCallId> {
        val calls = mutableListOf<StreamCallId>()
        for (i in 1..10) {
            calls.add(
                StreamCallId.fromCallCid("livestream:livereel${i}")
            )
        }

        return calls
    }
}
