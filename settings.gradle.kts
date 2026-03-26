pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "rum-android-sdk"
include(":sdk-demo-app")
include(":sdk-api")
include(":sdk-testing")
include(":sdk-core")
include(":sdk-plugin-crash")
include(":sdk-plugin-anr")
include(":sdk-storage")
include(":sdk-transport")
include(":sdk-plugin-network")
include(":sdk-plugin-error")
include(":sdk-plugin-page")
include(":sdk-plugin-startup")
include(":sdk-common")
