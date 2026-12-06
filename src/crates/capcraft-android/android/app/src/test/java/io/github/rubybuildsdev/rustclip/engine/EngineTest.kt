package io.github.rubybuildsdev.rustclip.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class EngineTest {
    @Test
    fun clockFormatsMinutesAndHours() {
        assertEquals("00:00", clock(0L))
        assertEquals("00:00", clock(-5_000_000L))
        assertEquals("00:07", clock(7_000_000L))
        assertEquals("02:05", clock(125_000_000L))
        assertEquals("1:02:03", clock(3_723_000_000L))
    }

    @Test
    fun seconds1FormatsOneDecimal() {
        assertEquals("0.0s", seconds1(0L))
        assertEquals("3.2s", seconds1(3_200_000L))
    }
}
