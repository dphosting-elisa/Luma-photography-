# Gallery Test - installable test app

Branch: connection-test
App: com.example.gallery, Gallery Test 1.0

To build in Android Studio:
1. Clone this repo, checkout branch connection-test
2. Open the folder in Android Studio - it will generate gradle-wrapper.jar on first open (binary, cannot be pushed via the GitHub API)
3. Sync Gradle, then Run on a phone (S23 Ultra, minSdk 29)

What it does: Pick photos button, shows picked photos in a 3-column grid. No editing, no auto, no network.

Files: settings.gradle.kts, build.gradle.kts, gradle.properties, app/build.gradle.kts, app/src/main/AndroidManifest.xml, app/src/main/java/com/example/gallery/GalleryActivity.kt, res values themes/strings.
