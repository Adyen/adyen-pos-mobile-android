@file:Suppress("UnstableApiUsage")

import java.io.FileInputStream
import java.util.Properties

rootProject.name = "Sample App"
include(
    ":app-default",
    ":app-dynamic",
    ":dynamic_sdk",
    ":app-manual-initialization",
)


pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }
}

val filePath: String =
    System.getenv("LOCAL_PROPS")
        ?: (rootProject.projectDir.absolutePath + "/local.properties")

val localProps = Properties()
    .apply {
        load(FileInputStream(filePath))
    }

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // See documentation on our Docs
        // https://docs.adyen.com/point-of-sale/ipp-mobile/tap-to-pay-android/integration-ttp/#add-sdk
        maven {
             url = uri("https://pos-mobile.cdn.adyen.com/adyen-pos-android")
            credentials(HttpHeaderCredentials::class) {
                name = "x-api-key"
                value = localProps.getProperty("cdn.live.xapikey")
            }
            authentication {
                create<HttpHeaderAuthentication>("header")
            }
        }
        maven {
            url = uri("https://pos-mobile-test.cdn.adyen.com/adyen-pos-android")
            credentials(HttpHeaderCredentials::class) {
                name = "x-api-key"
                value = localProps.getProperty("cdn.test.xapikey")
            }
            authentication {
                create<HttpHeaderAuthentication>("header")
            }
        }
    }
}
