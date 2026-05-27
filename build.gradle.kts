plugins {
    base
    id("architectury-plugin") version "3.5.166"
    id("dev.architectury.loom") version "1.14.473" apply false
    id("com.github.johnrengelman.shadow") version "8.1.1" apply false
}

architectury {
    minecraft = property("minecraft_version").toString()
}

allprojects {
    group = property("maven_group").toString()
    version = property("mod_version").toString()
}
