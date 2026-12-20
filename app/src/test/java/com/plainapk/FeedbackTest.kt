package com.plainapk

import org.junit.Assert.assertEquals
import org.junit.Test

class FeedbackTest {
    @Test fun email() {
        val f = Feedback.of("0.6.5", "29962937", "Android 16 (API 36)", "Google Pixel 9", "de-DE")
        assertEquals("Plain APK feedback (Android 0.6.5)", f.subject)
        assertEquals("\n\n--\nApp: Plain APK 0.6.5 (29962937)\nSystem: Android 16 (API 36)\nDevice: Google Pixel 9\nLanguage: de-DE\n", f.body)
        assertEquals(
            "mailto:support@borodutch.com?subject=Plain%20APK%20feedback%20%28Android%200.6.5%29&body=%0D%0A%0D%0A--%0D%0AApp%3A%20Plain%20APK%200.6.5%20%2829962937%29%0D%0ASystem%3A%20Android%2016%20%28API%2036%29%0D%0ADevice%3A%20Google%20Pixel%209%0D%0ALanguage%3A%20de-DE%0D%0A",
            f.url,
        )
        assertEquals("To: support@borodutch.com\nSubject: Plain APK feedback (Android 0.6.5)\n\nApp: Plain APK 0.6.5 (29962937)\nSystem: Android 16 (API 36)\nDevice: Google Pixel 9\nLanguage: de-DE\n", f.text)
        // Multi-byte text is encoded byte by byte, and an empty detail is left out
        assertEquals("mailto:support@borodutch.com?subject=Plain%20APK%20feedback%20%28Android%20%C3%A9%29&body=%0D%0A%0D%0A--%0D%0AApp%3A%20Plain%20APK%20%C3%A9%20%281%29%0D%0A", Feedback.of("é", "1", "", "", "").url)
    }
}
