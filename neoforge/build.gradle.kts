plugins {
    id("architectury-plugin")
    id("dev.architectury.loom")
    id("com.github.johnrengelman.shadow")
}

base {
    archivesName.set("${property("archives_name")}-neoforge")
}

architectury {
    platformSetupLoomIde()
    neoForge()
}

loom {
    silentMojangMappingsLicense()

    runs {
        named("client") {
            client()
            setConfigName("NeoForge Client")
            runDir("runs/neoforge-client")
            ideConfigGenerated(true)
        }
        named("server") {
            server()
            setConfigName("NeoForge Server")
            runDir("runs/neoforge-server")
            ideConfigGenerated(true)
        }
    }
}

repositories {
    mavenCentral()
    maven("https://maven.architectury.dev/")
    maven("https://maven.fabricmc.net/")
    maven("https://maven.neoforged.net/releases/")
}

val common by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}

val shadowCommon by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}

configurations.compileClasspath.get().extendsFrom(common)
configurations.runtimeClasspath.get().extendsFrom(common)
configurations.named("developmentNeoForge").get().extendsFrom(common)

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.officialMojangMappings())
    "neoForge"("net.neoforged:neoforge:${property("neoforge_version")}")
    modImplementation("io.github.spiceforgeio:bluespice-ngspice:${project.properties["bluespice_version"]}:all") {
        isTransitive = false
    }
    include("io.github.spiceforgeio:bluespice-ngspice:${project.properties["bluespice_version"]}:all") {
        isTransitive = false
    }

    common(project(path = ":common", configuration = "namedElements")) {
        isTransitive = false
    }
    shadowCommon(project(path = ":common", configuration = "transformProductionNeoForge")) {
        isTransitive = false
    }
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
}

tasks.shadowJar {
    configurations = listOf(shadowCommon)
    archiveClassifier.set("dev-shadow")
}

tasks.remapJar {
    inputFile.set(tasks.shadowJar.get().archiveFile)
    dependsOn(tasks.shadowJar)
    archiveClassifier.set(null as String?)
}

tasks.jar {
    archiveClassifier.set("dev")
}
