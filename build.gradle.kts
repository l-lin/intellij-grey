plugins {
    id("java")
    id("org.jetbrains.intellij.platform") version "2.2.1"
}

group = "lin.louis"
version = "0.0.1"

sourceSets {
    main {
        resources {
            srcDir("resources")
        }
    }
}

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        create("IC", "2025.1")
    }
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            sinceBuild = "251"
            untilBuild = provider { null }
        }
    }
}

tasks {
    buildPlugin {
        archiveBaseName.set("grey")
    }
}
