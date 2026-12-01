# LessonWidget (Android)

Android home-screen widget inspired by the schedule card in the supplied video.

## Schedule format
Edit one day at a time in the app, one lesson per line:
`Subject|Start|End|Room`
Example: `Algebra|9:20|10:00|3`
Room is optional. Time must be 24-hour `HH:mm`.

Days are selected from Monday through Sunday. The widget shows the next lesson today; if the day has no remaining lessons it shows the first lesson tomorrow. It also lists up to three subsequent lessons. Tap the widget to open the editor.

## Build
Open the `LessonWidget` folder in Android Studio (Giraffe or newer recommended). Let Gradle sync, then Build > Build APK(s). This project was prepared as source; APK compilation/device testing requires Android SDK and Gradle environment.
