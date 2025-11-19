# Livestream Feed for Stream Video

This sample Android project shows how to build a TikTok-style feed that plays a queue of Stream Video livestreams using Jetpack Compose. It boots a `LivestreamReelScreen` backed by the Stream Video Android SDK, connects a demo user, and cycles through a list of call IDs (`livestream:livereel1` … `livestream:livereel10`). 

## Getting Started

1. Clone the repo and open it in Android Studio Giraffe or newer.
2. Replace the placeholder `API_KEY`, `USER_ID`, and `TOKEN_FOR_USER` in `MainActivity.kt` with values from your Stream dashboard or demo backend.
3. Run the `app` configuration on an emulator or a device that has Google Play services.
4. You must run the calls `livestream:livereel1` … `livestream:livereel10` via another platform e.g. React. The calls should be configured as livestreams and be started i.e. `call.goLive()`

## What You'll See

- A vertically swipeable list of livestream calls rendered via `LivestreamReelScreen`.
- Automatic Stream Video client initialization with the supplied credentials.
- A simple example of combining Compose UI with Stream's livestream components.

For detailed docs, visit [getstream.io/video/docs](https://getstream.io/video/docs/).
