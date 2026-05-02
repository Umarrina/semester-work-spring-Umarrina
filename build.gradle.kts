plugins {
    java
    id("org.springframework.boot") version "3.4.4"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.liquibase.gradle") version "2.2.2"
    id("org.openapi.generator") version "7.10.0"
}

group = "ru.kpfu.itis"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.postgresql:postgresql:42.7.3")
    implementation("org.liquibase:liquibase-core:4.27.0")
    implementation("io.swagger.core.v3:swagger-annotations:2.2.25")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

openApiGenerate {
    generatorName.set("spring")
    inputSpec.set("$projectDir/src/main/resources/api.yaml")
    outputDir.set("$buildDir/generated")
    modelPackage.set("ru.kpfu.itis.amirova.api.generated.dto")
    apiPackage.set("ru.kpfu.itis.amirova.api.generated.api")
    configOptions.set(mapOf(
        "useJakartaEe" to "true",
        "useSpringBoot3" to "true",
        "library" to "spring-boot",
        "interfaceOnly" to "true",
        "skipDefaultInterface" to "true",
        "useBeanValidation" to "true",
        "useTags" to "true",
        "dateLibrary" to "java8",
        "openApiNullable" to "false"
    ))
}

sourceSets {
    main {
        java {
            srcDir("$buildDir/generated/src/main/java")
        }
    }
}

tasks.compileJava {
    dependsOn(tasks.openApiGenerate)
}