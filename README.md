This is a Kotlin Multiplatform project targeting Android, iOS.

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…

### Local library dependency

`shared` depends on `xyz.louis.strings:strings`, the `Strings` project living next to
this one. It is consumed from the local Maven repository, so it must be published first:

```shell
cd ../Strings && ./gradlew publishToMavenLocal
```

Republish (and bump the version in the library's `build.gradle.kts`) after changing it.

The `shared` module also applies the `kstrings` Gradle plugin published from `../Strings`.
Configuring the project bootstraps `shared/src/resources/strings/strings.yml` when no YAML
string file exists yet, and compiles the generated
`shared/build/generated/kstrings/commonMain/kotlin/.../StringsBundle.kt`.

Strings are read through the generated key accessors, like Compose Resources:

```kotlin
Text(stringResource(Strings.hello))
Text(stringResource(Strings.greeting, "Lou"))
val plain = getString(Strings.greeting, "Lou") // outside composition
```

The locale comes from Compose (`Locale.current`), so `@Preview(locale = "fr")` previews the French
strings without any extra setup. The generated code uses Compose runtime and `ui-text`;
`xyz.louis.strings:strings` brings both transitively.
