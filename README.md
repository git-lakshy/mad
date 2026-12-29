# MAD Lab: Android projects

Each folder is a standalone Android Studio project.

| Folder | App |
|---|---|
| `BusinessCard` | Business card layout |
| `Calculator` | Basic calculator |
| `Wallpaper` | Changes the wallpaper on each button click |
| `Counter` | Start/stop counter using a thread and handler |
| `Signup` | Sign up, log in and welcome screens |

## Run a project

1. `git clone https://github.com/git-lakshy/mad.git`
2. In Android Studio: **File > Open**, then pick **one project folder** (for example `mad/Calculator`), not `mad` itself.
3. Wait for Gradle Sync to finish. The first sync needs internet.
4. Press **Run**.

## Versions used by every project

| Tool | Version | Set in |
|---|---|---|
| Android Studio | Panda 3 (2025.3.3) **or newer** | your computer |
| Android Gradle Plugin (AGP) | 9.1.1 | `gradle/libs.versions.toml` |
| Gradle | 9.3.1 | `gradle/wrapper/gradle-wrapper.properties` |
| JDK for Gradle | 21 | `gradle/gradle-daemon-jvm.properties` |
| Android SDK | API 37 | `app/build.gradle.kts` |

**Do not click "Upgrade AGP"** when Android Studio offers it. Upgrading on one computer and pushing it is how the other computers break.

## Fixing version errors

**"The project is using an incompatible version (AGP 9.1.1) of the Android Gradle plugin"**
Your Android Studio is too old. Update it (**Help > Check for Updates**). If you cannot update it (a lab PC), the message says which AGP version it supports:

1. Put that version in `gradle/libs.versions.toml`: `agp = "x.y.z"`
2. Put the matching Gradle version in `gradle/wrapper/gradle-wrapper.properties` (the `distributionUrl` line). Look it up at <https://developer.android.com/build/releases/gradle-plugin>
3. **File > Sync Project with Gradle Files**

Going below AGP 9 also needs changes in `app/build.gradle.kts`, because the `compileSdk { }` and `optimization { }` blocks use newer syntax.

**"Minimum supported Gradle version is X"**
AGP and Gradle do not match. In `gradle/wrapper/gradle-wrapper.properties`, change the number in `distributionUrl` to X, then sync.

**"Unsupported class file major version" or "Gradle requires JVM 17 or later"**
Wrong Java. Go to **Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK** and choose the bundled **jbr-21**.

**"Failed to find target with hash string android-37"**
Go to **Tools > SDK Manager** and install the Android API 37 platform.

**"SDK location not found"**
Delete `local.properties` and reopen the project. Android Studio creates it again for that computer.

**Something is stuck or broken after changing versions**
**File > Invalidate Caches > Invalidate and Restart**, or close Android Studio and delete the project's `.gradle`, `.idea` and `build` folders.

**You changed versions by mistake**
Run `git restore .` inside the repository. This discards **all** uncommitted changes, including code edits.
