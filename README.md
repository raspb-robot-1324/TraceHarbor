# Trace Harbor

A route puzzle for a PICO spatial window. Navigate a 5×5 harbor from the top left to the dock. Select adjacent water tiles, collect numbered buoys in order and avoid reefs and your own wake.

Three charts are playable in the implementation. Blue highlights show legal moves. Hint searches for a complete route from the current position and marks its next tile in gold. If the route is blocked, undo or reset. Finish a chart to unlock the next one.

The standalone check solves each chart and replays its moves, testing undo and duplicate moves along the way.

## Build and test

Created with PICO CLI using the planar template and PICO Spatial SDK 6.3.4. Built with AI assistance from Codex. The app uses a PICO DefaultWindowContainer with Compose controls. Headset interaction has yet to be verified.

Use JDK 21 and Android SDK platform 35. Set ANDROID_HOME to your SDK directory, then run `./gradlew assembleDebug`. With a connected PICO device or emulator, run `pico-cli app install app/build/outputs/apk/debug/app-debug.apk` and open the app from the launcher.

To run the logic checks separately with Kotlin 2.x and a JDK, use the following commands from the repository root.

```sh
kotlinc app/src/main/java/dev/orbit/traceharbor/content/Route.kt checks/*.kt -include-runtime -d /tmp/TraceHarbor-check.jar
java -jar /tmp/TraceHarbor-check.jar
```
