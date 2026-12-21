pluginManagement {
    repositories {
        maven {
            name = "framefork"
            url = uri("https://maven.framefork.org")
            content { includeGroupAndSubgroups("org.framefork.build") }
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.framefork.build") version "0.11.0"
}

framefork {
    minJavaVersion = 17
    jdkVersion = 21
}

rootProject.name = "spring-properties-order-by-configurations"
