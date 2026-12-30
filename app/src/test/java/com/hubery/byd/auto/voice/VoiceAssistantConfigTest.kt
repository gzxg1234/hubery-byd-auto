package com.hubery.byd.auto.voice

import org.junit.Assert.assertEquals
import org.junit.Test

class VoiceAssistantConfigTest {
    @Test
    fun `idle timeout accepts five and ten seconds`() {
        assertEquals(5, VoiceAssistantConfig(idleTimeoutSeconds = 5).clampedIdleTimeoutSeconds())
        assertEquals(10, VoiceAssistantConfig(idleTimeoutSeconds = 10).clampedIdleTimeoutSeconds())
    }
}
