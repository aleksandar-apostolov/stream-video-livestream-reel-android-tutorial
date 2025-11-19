package io.getstream.android.livestream.examples.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.getstream.video.android.compose.ui.components.livestream.LivestreamPlayer
import io.getstream.video.android.compose.ui.components.video.config.videoRenderConfig
import io.getstream.video.android.core.StreamVideo
import io.getstream.video.android.model.StreamCallId
import kotlin.math.roundToInt


@Composable
fun LivestreamReelScreen(
    modifier: Modifier = Modifier,
    cids: List<StreamCallId>,
) {
    if (cids.isEmpty()) {
        EmptyReelState(modifier)
        return
    }

    val maxPreload = remember(cids) { (cids.size - 1).coerceAtLeast(0) }
    var preloadPageCount = remember { mutableIntStateOf(0) }
    preloadPageCount.intValue = preloadPageCount.intValue.coerceIn(0, maxPreload)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        PreloadSelector(
            currentValue = preloadPageCount.intValue,
            maxValue = maxPreload,
            onValueChanged = { preloadPageCount.intValue = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        )

        ReelPager(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            cids = cids,
            preloadPageCount = preloadPageCount.intValue,
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ReelPager(
    cids: List<StreamCallId>,
    modifier: Modifier = Modifier,
    preloadPageCount: Int,
) {
    val pagerState = rememberPagerState(pageCount = { cids.size })
    val currentPage by remember { derivedStateOf { pagerState.currentPage } }

    Box(modifier = modifier.fillMaxSize()) {
        VerticalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = preloadPageCount,
        ) { page ->
            val call = cids[page]
            LivestreamCallPage(
                cid = call
            )
        }

        PagerIndicator(
            currentPage = currentPage,
            pageCount = cids.size,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 20.dp),
        )
    }
}

@Composable
private fun PreloadSelector(
    currentValue: Int,
    maxValue: Int,
    onValueChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(top = 20.dp)) {
        Text(
            text = "Pages to preload: $currentValue",
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = "Pages already buffered beyond the one you see",
            color = Color.White.copy(alpha = 0.8f),
            style = MaterialTheme.typography.bodySmall,
        )
        Slider(
            value = currentValue.toFloat(),
            onValueChange = { newValue -> onValueChanged(newValue.roundToInt()) },
            valueRange = 0f..maxValue.toFloat(),
            steps = (maxValue - 1).coerceAtLeast(0),
            enabled = maxValue > 0,
        )
    }
}

@Composable
private fun LivestreamCallPage(
    cid: StreamCallId,
    modifier: Modifier = Modifier,
) {
    val call = remember(cid) { StreamVideo.instance().call(cid.type, cid.id) }
    var isJoining = remember(cid) { mutableStateOf(true) }

    LaunchedEffect(call) {
        isJoining.value = true
        try {
            call.join()
        } finally {
            isJoining.value = false
        }
    }
    DisposableEffect(call) {
        onDispose {
            call.leave()
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LivestreamPlayer(
            call = call,
            modifier = Modifier.fillMaxSize(),
            videoRendererConfig = videoRenderConfig {
                fallbackContent = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }
            }
        )
        if (isJoining.value) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = Color.White)
            }
        }
    }
}

@Composable
private fun PagerIndicator(
    currentPage: Int,
    pageCount: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        repeat(pageCount) { index ->
            val isActive = index == currentPage
            Box(
                modifier = Modifier
                    .size(width = 6.dp, height = if (isActive) 26.dp else 14.dp)
                    .background(
                        color = Color.White.copy(alpha = if (isActive) 0.95f else 0.35f),
                        shape = CircleShape,
                    ),
            )
        }
    }
}

@Composable
private fun EmptyReelState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "No livestreams yet",
            color = Color.White.copy(alpha = 0.8f),
            style = MaterialTheme.typography.titleMedium,
        )
    }
}
