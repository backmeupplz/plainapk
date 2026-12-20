package com.plainapk

/**
 * *Send feedback*: the email the top bar's button opens, worded like Plaintext's (#1575). The details are the app, the
 * system, the device model and the language, never the apps on the phone or anything the person tracks.
 */
class Feedback(val subject: String, val body: String, val url: String, val text: String) {
    companion object {
        const val SUPPORT = "support@borodutch.com"

        fun of(version: String, build: String, os: String, device: String, language: String): Feedback {
            val subject = "Plain APK feedback (Android $version)"
            val details = listOf("App" to "Plain APK $version ($build)", "System" to os, "Device" to device, "Language" to language)
                .filter { it.second.isNotBlank() }
                .joinToString("") { "${it.first}: ${it.second}\n" }
            val body = "\n\n--\n$details"
            val url = "mailto:$SUPPORT?subject=${encode(subject)}&body=${encode(body.replace("\n", "\r\n"))}"
            return Feedback(subject, body, url, "To: $SUPPORT\nSubject: $subject\n\n$details")
        }

        /** Percent-encodes all but RFC 3986's unreserved characters, as `mailto:` needs (URLEncoder writes spaces as +). */
        private fun encode(s: String) = s.toByteArray().joinToString("") { b ->
            val c = b.toInt() and 0xFF
            if (c.toChar().let { it in 'A'..'Z' || it in 'a'..'z' || it in '0'..'9' || it in "-._~" }) c.toChar().toString() else String.format(java.util.Locale.ROOT, "%%%02X", c)
        }
    }
}
