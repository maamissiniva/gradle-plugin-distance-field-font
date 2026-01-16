
plugins {
    id("eclipse")
    id("com.gradle.plugin-publish") version "2.0.0"
}

java.toolchain.languageVersion.set(JavaLanguageVersion.of(8))

eclipse.project.name = "_github_gradle-plugin-distance-field-font"

group   = "io.github.maamissiniva"
version = "0.1.0"

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation ("io.github.maamissiniva:maamissiniva-bitmap-font-descriptor:0.1.0")
    implementation ("io.github.maamissiniva:maamissiniva-distance-field-font:0.1.1")
}

gradlePlugin {
    website = "https://github.com/maamissiniva/gradle-plugin-distance-field-font"
    vcsUrl  = "https://github.com/maamissiniva/gradle-plugin-distance-field-font.git"
    plugins {
        register("distance-field-font-plugin") {
            id          = "io.github.maamissiniva.distance-field-font"
            displayName = "Plugin to generate distance font from tff"
            description = "Plugin to generate distance font from tff"
            tags.addAll("bitmapfont", "distancefield") 
            implementationClass = "maamissiniva.gradle.plugin.distancefieldfont.DistanceFieldFontPlugin"
        }
    }
}
