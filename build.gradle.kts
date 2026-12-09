buildscript {
    // Transitive dependencies with published advisories (OSV/GHSA) that the
    // current stable AGP, Lint and Media3 still request. Versions are only
    // raised to the patched release, never lowered, and the Guava flavor
    // (-jre/-android) of the request is preserved. Re-audit and prune this
    // list whenever AGP or Media3 is upgraded.
    val advisoryFloors = mapOf(
        "com.google.guava:guava" to "33.8.0-jre", // GHSA-xxph-c9ww-hj94
        "org.apache.commons:commons-lang3" to "3.22.0", // GHSA-j288-q9x7-2f5v
        "org.apache.httpcomponents:httpclient" to "4.5.14", // GHSA-7r82-7xv7-xcpj
        "org.bitbucket.b_c:jose4j" to "0.9.7", // GHSA-3677-xxcr-wjqv
        "org.bouncycastle:bcpkix-jdk18on" to "1.87", // GHSA-wg6q-6289-32hp
        "org.bouncycastle:bcprov-jdk18on" to "1.87", // GHSA-9pwp-9qqc-pr26, GHSA-qp49-qgx5-5m26
        "org.bouncycastle:bcutil-jdk18on" to "1.87", // kept aligned with bcprov/bcpkix
        "org.jdom:jdom2" to "2.0.6.1", // GHSA-2363-cqg2-863c
    )
    fun numbers(version: String) = Regex("\\d+").findAll(version.substringBefore('-')).map { it.value.toInt() }.toList()
    fun isOlder(version: String, floor: String): Boolean {
        val a = numbers(version)
        val b = numbers(floor)
        for (i in 0 until maxOf(a.size, b.size)) {
            val diff = a.getOrElse(i) { 0 } - b.getOrElse(i) { 0 }
            if (diff != 0) return diff < 0
        }
        return false
    }
    val raiseTo: (String, String, String?) -> String? = { group, name, version ->
        val floor = advisoryFloors["$group:$name"]
        if (floor == null || version.isNullOrEmpty() || !isOlder(version, floor)) null
        else {
            val flavor = version.substringAfter('-', "")
            if (flavor.isEmpty()) floor else floor.substringBefore('-') + "-" + flavor
        }
    }
    extra["owntvAdvisoryFloor"] = raiseTo

    configurations.configureEach {
        resolutionStrategy.eachDependency {
            raiseTo(requested.group, requested.name, requested.version)?.let {
                useVersion(it)
                because("Patched release for a published advisory in a build-tool dependency")
            }
        }
    }
}

plugins {
    id("com.android.application") version "9.5.3" apply false
    // AGP 9 compiles Kotlin itself (built-in Kotlin). These Kotlin compiler
    // plugins also select the Kotlin Gradle plugin version used by AGP.
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.5.0" apply false
}

@Suppress("UNCHECKED_CAST")
val advisoryFloor = extra["owntvAdvisoryFloor"] as (String, String, String?) -> String?

allprojects {
    // AGP resolves Lint in a detached configuration. A metadata rule reaches
    // that classpath (and the APK runtime classpath) without replacing tasks
    // or suppressing Lint checks.
    dependencies.components.all {
        allVariants {
            withDependencies {
                forEach { dependency ->
                    advisoryFloor(dependency.group, dependency.name, dependency.versionConstraint.requiredVersion)
                        ?.let { patched -> dependency.version { require(patched) } }
                }
            }
        }
    }
}
