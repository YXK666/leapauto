package com.leapauto.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class AppBrandingTest {
    private fun projectRoot(): File {
        val workingDirectory = requireNotNull(System.getProperty("user.dir"))
        return generateSequence(File(workingDirectory)) { it.parentFile }
            .first { File(it, "app/src/main").isDirectory }
    }

    @Test
    fun `application branding matches 零跑智控 with preserved package id`() {
        val root = projectRoot()
        val stringsXml = File(root, "app/src/main/res/values/strings.xml").readText()
        val gradleKts = File(root, "app/build.gradle.kts").readText()
        val screenKt = File(root, "app/src/main/java/com/leapauto/app/ui/LeapAutoScreen.kt").readText()
        val controlServiceKt = File(root, "app/src/main/java/com/leapauto/app/ControlService.kt").readText()
        val chargeNotificationKt = File(root, "app/src/main/java/com/leapauto/app/ChargeNotificationManager.kt").readText()
        val externalMapKt = File(root, "app/src/main/java/com/leapauto/app/ExternalMapLauncher.kt").readText()
        val shortcutKt = File(root, "app/src/main/java/com/leapauto/app/ShortcutControlActivity.kt").readText()

        assertTrue(stringsXml.contains("<string name=\"app_name\">零跑智控</string>"))
        assertTrue(stringsXml.contains("<string name=\"widget_compact_name\">零跑智控 2×2</string>"))
        assertTrue(gradleKts.contains("val apkDisplayName = \"零跑智控\""))
        assertTrue(gradleKts.contains("applicationId = \"com.leapauto.app\""))
        assertTrue(Regex("""val apkVersionName = "\d+\.\d+\.\d+"""").containsMatchIn(gradleKts))
        assertTrue(Regex("""versionCode = \d+""").containsMatchIn(gradleKts))
        assertFalse(stringsXml.contains("离谱汽车"))
        assertFalse(screenKt.contains("离谱汽车"))
        assertFalse(chargeNotificationKt.contains("离谱汽车"))
        assertFalse(externalMapKt.contains("离谱汽车"))
        assertFalse(shortcutKt.contains("离谱汽车"))
        assertTrue(AppReleaseInfo.currentReleaseNotes.isNotBlank())
    }
}
