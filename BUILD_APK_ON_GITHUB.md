# Get the APK via GitHub Actions

1. Create a GitHub account or sign in.
2. Create a new repository (e.g. `LessonWidget`).
3. Upload the contents of this folder to the repository (including `.github/workflows/build-apk.yml`).
4. Open the repository's **Actions** tab. Select **Build LessonWidget APK**, then **Run workflow** if it has not started automatically.
5. Wait for the run to finish successfully (green check).
6. Open the completed run and download the artifact **LessonWidget-debug-apk**.
7. Extract the downloaded artifact ZIP; it contains `app-debug.apk`. Transfer it to the Android phone and install it. Android may ask to allow installation from that source.

This produces a debug APK. It has not been tested on-device in this environment.
