import org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsRootExtension
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
}

kotlin {
    js(IR) {
        browser()
        binaries.executable()
    }

    sourceSets {
        val jsMain by getting {
            dependencies {
                implementation(projects.commonClient)

                implementation(compose.runtime)
                implementation(compose.html.core)

                implementation(npm("chart.js", "3.9.1", generateExternals = false))
            }
        }
    }
}

rootProject.plugins.withType<YarnPlugin> {
    rootProject.the<YarnRootExtension>().apply {
        // Pin transitive npm packages to patched versions
        resolution("ajv", "8.20.0")
        resolution("body-parser", "1.20.9")
        resolution("brace-expansion", "2.1.7")
        resolution("braces", "3.0.3")
        resolution("browserslist", "4.28.7")
        resolution("compression", "1.8.2")
        resolution("cookie", "0.7.2")
        resolution("cross-spawn", "7.1.1")
        resolution("diff", "5.2.2")
        resolution("engine.io", "6.6.13")
        resolution("express", "4.22.2")
        resolution("flatted", "3.4.2")
        resolution("follow-redirects", "1.16.2")
        resolution("http-proxy-middleware", "2.0.12")
        resolution("js-yaml", "4.3.2")
        resolution("launch-editor", "2.14.2")
        resolution("lodash", "4.18.1")
        resolution("micromatch", "4.0.8")
        resolution("minimatch", "5.1.8")
        resolution("nanoid", "3.3.18")
        resolution("on-headers", "1.1.0")
        resolution("path-to-regexp", "0.1.13")
        resolution("picomatch", "2.3.2")
        resolution("proxy-addr", "2.0.8")
        resolution("qs", "6.16.1")
        resolution("send", "0.19.2")
        resolution("serialize-javascript", "7.1.3")
        resolution("serve-static", "1.16.3")
        resolution("shell-quote", "1.11.0")
        resolution("socket.io", "4.8.3")
        resolution("socket.io-parser", "4.2.7")
        resolution("source-map-js", "1.2.2")
        resolution("terser", "5.51.3")
        resolution("tmp", "0.2.7")
        resolution("ua-parser-js", "0.7.33")
        resolution("uuid", "11.1.1")
        resolution("webpack-dev-middleware", "7.4.6")
        resolution("websocket-driver", "0.8.3")
        resolution("ws", "8.23.0")
    }
    rootProject.the<NodeJsRootExtension>().apply {
        // serialize-javascript 7 requires Node 20+, the plugin default is 18
        nodeVersion = "22.24.0"
        versions.webpack.version = "5.104.1"
        versions.webpackDevServer.version = "5.2.6"
    }
}

compose {
    kotlinCompilerPlugin.set("1.5.0")
}

tasks.withType<KotlinCompile>().configureEach {
    kotlinOptions {
        val arguments = listOf(
            "-progressive",
            "-Xopt-in=kotlin.RequiresOptIn"
        )
        freeCompilerArgs = freeCompilerArgs + arguments
        jvmTarget = "11"
    }
}