# TaskTracker

TaskTracker is a native Android task manager built with Kotlin and Jetpack Compose. Add a task, mark it as complete, and switch between **All** and **Completed** to see what you’ve finished.

 [View CI runs](../../actions/workflows/android-e2e.yml)

## Tech stack

| Area | Languages and tools |
| --- | --- |
| Android app | Kotlin, Jetpack Compose |
| Build | Gradle, Android SDK, JDK 17 |
| End-to-end tests | Python, pytest, Appium, UiAutomator2 |
| CI/CD configuration | GitHub Actions (YAML), Android Emulator |

## CI/CD

The [GitHub Actions workflow](.github/workflows/android-e2e.yml) automates the build and test stages of the CI/CD pipeline. It builds the debug APK, starts an Android API 35 emulator on an Ubuntu runner, and runs the Python end-to-end suite against the app. The workflow uploads the pytest report (`test-results.xml`) and Appium server log (`appium.log`) as artifacts so failures can be investigated after a run. It does not publish the app to Google Play.

## End-to-end coverage

| Scenario | Expected behavior |
| --- | --- |
| Add a task | The new task appears in the **All** tab. |
| Complete a task | A task marked as complete appears in **Completed**. |
| Filter tasks | **Completed** shows only completed tasks; **All** shows both pending and completed tasks. |

The tests interact with the Compose UI through accessibility IDs rather than screen coordinates.

## Run locally

Open the project in Android Studio, select an emulator or a connected Android device, and run the `app` configuration. To build the debug APK from the repository root instead:

```bash
./gradlew :app:assembleDebug
```

### Run the E2E suite

With the debug APK built, an emulator running, and Appium with the UiAutomator2 driver installed, start the server in a separate terminal:

```bash
appium
```

Then run the following from the repository root (macOS/Linux):

```bash
export TASK_TRACKER_APK="$PWD/app/build/outputs/apk/debug/app-debug.apk"
cd e2e
python3 -m venv .venv
source .venv/bin/activate
python -m pip install -r requirements.txt
python -m pytest -v
```
## Screenshot

![Task Tracker screen](screenshot.png)
