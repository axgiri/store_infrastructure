import java.util.Properties
import java.io.FileInputStream

plugins {
	java
	id("org.springframework.boot") version "4.0.1"
	id("io.spring.dependency-management") version "1.1.7"
	id("org.sonarqube") version "7.1.0.6387"
}

val envProps = Properties()
val envFile = rootProject.file(".env")
if (envFile.exists()) {
	envProps.load(FileInputStream(envFile))
}

fun getEnv(key: String): String {
	return envProps.getProperty(key) ?: System.getenv(key)  ?: error("$key is not set in .env or environment variables")
}

group = "com.github"
version = "0.0.1-SNAPSHOT"
description = "infrastructure for auth, client, notification-reports, ol_chat"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

sonar {
	properties {
		property("sonar.projectKey",  "store_infrastructure")
		property("sonar.projectName", "store_infrastructure")
		property("sonar.sources",     "src/main/java")
		property("sonar.tests",       "src/test/java")
		property("sonar.language",    "java")
		property("sonar.host.url", getEnv("SONAR_HOST_URL"))
		property("sonar.token",    getEnv("SONAR_TOKEN"))
	}
}