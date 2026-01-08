plugins {
    `java-library`
    id("io.papermc.paperweight.userdev")
}

repositories {
    maven(url = "https://central.sonatype.com/repository/maven-snapshots/") // MechanicsCore Snapshots
}

dependencies {
    compileOnly(project(":weaponmechanics-core"))

    compileOnly(libs.mechanicsCore)
    //implementation(files("depends/mechanicscore-build-4.2.2.jar"))
    compileOnly(libs.foliaScheduler)

    paperweight.paperDevBundle("1.20.6-R0.1-SNAPSHOT")
}