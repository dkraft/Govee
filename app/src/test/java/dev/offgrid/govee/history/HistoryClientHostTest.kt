package dev.offgrid.govee.history

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HistoryClientHostTest {
    private fun p(s: String) = HistoryClient.parseHost(s)

    @Test
    fun bareHostGetsDefaultPort() {
        assertEquals(ServerEndpoint("http", "powhvm6.internal", 8787), p("powhvm6.internal"))
        assertEquals(ServerEndpoint("http", "powhvm6.internal", 8787), p("  powhvm6.internal/ "))
        assertEquals(ServerEndpoint("http", "10.0.0.240", 8787), p("10.0.0.240"))
    }

    @Test
    fun hostPortAndUrl() {
        assertEquals(ServerEndpoint("http", "powhvm6.internal", 9000), p("powhvm6.internal:9000"))
        assertEquals(ServerEndpoint("http", "10.0.0.240", 8787), p("http://10.0.0.240:8787/"))
        assertEquals(ServerEndpoint("https", "powhvm6.internal", 443), p("HTTPS://powhvm6.internal:443/v1"))
    }

    @Test
    fun rejectsJunk() {
        assertNull(p(""))
        assertNull(p("ftp://powhvm6.internal"))
        assertNull(p("powhvm6.internal:abc"))
        assertNull(p("powhvm6.internal:70000"))
        assertNull(p("bad host"))
    }
}
