import java.util.Properties

plugins {
    base
    id("io.ia.sdk.modl") version("0.1.1")
    id("org.barfuin.gradle.taskinfo") version "2.1.0"
}

allprojects {
    version = "1.0.0"
    group = "com.jeremyeisenschenk"
}

val signingProperties = Properties()
listOf(file("sign.props"), file("${System.getProperty("user.home")}/sign.props"))
    .firstOrNull { it.exists() }
    ?.inputStream()
    ?.use { signingProperties.load(it) }

signingProperties.forEach { key, value ->
    extensions.extraProperties[key.toString()] = value.toString()
}

ignitionModule {
    fileName.set("ReactFlowComponents")
    name.set("ReactFlowComponents")
    id.set("com.jeremyeisenschenk.reactflowcomponents")
    moduleVersion.set("${project.version}")
    moduleDescription.set("A Perspective module that adds a React Flow based process flow component.")
    requiredIgnitionVersion.set("8.3.0")
    license.set("license.html")

    moduleDependencies.put("com.inductiveautomation.perspective", "DG")

    projectScopes.putAll(
        mapOf(
            ":gateway" to "G",
            ":web" to "G",
            ":designer" to "D",
            ":common" to "GD"
        )
    )

    hooks.putAll(
        mapOf(
            "com.jeremyeisenschenk.gateway.ReactFlowGatewayHook" to "G",
            "com.jeremyeisenschenk.designer.ReactFlowDesignerHook" to "D"
        )
    )
    freeModule.set(true)
    skipModlSigning.set(false)
}

val deepClean by tasks.registering {
    dependsOn(allprojects.map { "${it.path}:clean" })
    description = "Executes clean tasks and remove node plugin caches."
    doLast {
        delete(file(".gradle"))
    }
}

// Patch module.xml to add makerEditionCompatible tag
tasks.named("zipModule") {
    doFirst {
        val moduleXmlFile = file("build/moduleContent/module.xml")
        if (moduleXmlFile.exists()) {
            val content = moduleXmlFile.readText()
            if (!content.contains("<makerEditionCompatible>true</makerEditionCompatible>")) {
                val patched = content.replace(
                    "<freeModule>true</freeModule>",
                    "<freeModule>true</freeModule>\n\t\t<makerEditionCompatible>true</makerEditionCompatible>"
                )
                moduleXmlFile.writeText(patched)
            }
        }
    }
}
