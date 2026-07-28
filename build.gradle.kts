allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

val newBuildDir: Directory = rootProject.layout.buildDirectory.dir("../../build").get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}
subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
subprojects {

    val ext = extensions.findByName("android")

    if (ext != null) {

        val namespaceProperty = ext.javaClass.getMethod("getNamespace").invoke(ext)

        if (namespaceProperty == null) {

            ext.javaClass.getMethod("setNamespace", String::class.java).invoke(ext, project.group.toString())

        }

    }

}