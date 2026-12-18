plugins {
    kotlin("multiplatform") version "2.4.20"
    `maven-publish`
}

group = "top.stellortus"
version = providers.gradleProperty("version").getOrElse("1.4.0")

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(17)
    jvm {
        testRuns["test"].executionTask.configure { useJUnitPlatform() }
    }
    js {
        binaries.library()
        nodejs()
        browser {
            testTask {
                useKarma { useChromeHeadless() }
            }
        }
    }
    mingwX64()
    linuxX64()
    linuxArm64()
    macosX64()
    macosArm64()
    sourceSets {
        commonTest.dependencies { implementation(kotlin("test")) }
        jvmTest.dependencies {
            implementation(kotlin("test-junit5"))
            runtimeOnly("org.junit.platform:junit-platform-launcher")
        }
    }
}
