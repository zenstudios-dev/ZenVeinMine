plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "ZenVeinMine"

val zenLibDir = providers.gradleProperty("zenLibDir").orNull?.let(::file) ?: file("../ZenLib")

if (zenLibDir.resolve("settings.gradle.kts").isFile) {
  includeBuild(zenLibDir)
}
