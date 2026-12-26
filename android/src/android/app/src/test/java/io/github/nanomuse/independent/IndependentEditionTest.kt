package io.github.nanomuse.independent

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class IndependentEditionTest {
    @Test fun `no relay is configured by default`() {
        assertNull(IndependentEdition.relayBase(null))
        assertNull(IndependentEdition.relayBase("  "))
    }

    @Test fun `original developer relay domains are rejected`() {
        assertNull(IndependentEdition.relayBase("https://cloud.nanomuse.cn"))
        assertNull(IndependentEdition.relayBase("https://nanomuse.cn/path"))
        assertNull(IndependentEdition.relayBase("https://api.nanomuse.cn"))
        assertFalse(IndependentEdition.isAllowedRelay("https://cloud.nanomuse.cn"))
    }

    @Test fun `a separately operated relay remains configurable`() {
        assertEquals("https://relay.example.org/nm", IndependentEdition.relayBase(" https://relay.example.org/nm/ "))
        assertTrue(IndependentEdition.isAllowedRelay("https://relay.example.org"))
        assertTrue(IndependentEdition.isAllowedRelay("http://192.168.1.10:8790"))
    }

    @Test fun `upstream community and update services are disabled`() {
        assertFalse(IndependentEdition.communityFeedEnabled)
        assertFalse(IndependentEdition.upstreamUpdatesEnabled)
        assertFalse(IndependentEdition.upstreamPromptsEnabled)
    }
}
