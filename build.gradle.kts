plugins {
    application
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
        vendor.set(JvmVendorSpec.ADOPTIUM)
    }
}

application {
    mainClass.set("kata.Main")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // https://docs.junit.org/current/user-guide/
    testImplementation(platform("org.junit:junit-bom:6.0.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    
    // https://assertj.github.io/doc/
    // https://github.com/assertj/assertj-examples
    testImplementation("org.assertj:assertj-core:3.27.6")

    // https://site.mockito.org/
    // https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html
    testImplementation("org.mockito:mockito-core:5.20.0")
}
