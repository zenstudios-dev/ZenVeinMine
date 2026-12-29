plugins {
  java
  id("com.diffplug.spotless") version "8.12.0"
}

group = "com.zenstudios"

version = "0.1.0-SNAPSHOT" // x-release-please-version

val paperApiVersion = providers.gradleProperty("paperApiVersion").getOrElse("1.21-R0.1-SNAPSHOT")
val zenLibVersion = providers.gradleProperty("zenLibVersion").getOrElse("0.1.0-SNAPSHOT")
val buildJava = providers.gradleProperty("buildJava").getOrElse("21").toInt()

repositories {
  mavenCentral()
  maven("https://repo.papermc.io/repository/maven-public/")
  mavenLocal()
}

dependencies {
  compileOnly("io.papermc.paper:paper-api:$paperApiVersion")
  compileOnly("com.zenstudios:zenlib:$zenLibVersion")

  testImplementation("io.papermc.paper:paper-api:$paperApiVersion")
  testImplementation("com.zenstudios:zenlib:$zenLibVersion")
  testImplementation(platform("org.junit:junit-bom:5.14.5"))
  testImplementation("org.junit.jupiter:junit-jupiter")
  testImplementation("org.mockito:mockito-core:5.25.0")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(buildJava)) }

tasks.withType<JavaCompile>().configureEach {
  options.release.set(21)
  options.encoding = "UTF-8"
  options.compilerArgs.addAll(listOf("-Xlint:all", "-Werror"))
}

tasks.test { useJUnitPlatform() }

tasks.processResources {
  val props = mapOf("version" to project.version.toString())
  inputs.properties(props)
  filteringCharset = "UTF-8"
  filesMatching("paper-plugin.yml") { expand(props) }
}

tasks.jar {
  archiveBaseName.set("ZenVeinMine")
  archiveVersion.set(project.version.toString())
}

tasks.withType<AbstractArchiveTask>().configureEach {
  isPreserveFileTimestamps = false
  isReproducibleFileOrder = true
}

spotless {
  java {
    target("src/**/*.java")
    googleJavaFormat("2.0.0")
    removeUnusedImports()
    trimTrailingWhitespace()
    endWithNewline()
  }
  kotlinGradle {
    target("*.gradle.kts")
    ktfmt("0.64")
  }
}
