package net.bitsailor.compbaro

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun barometricConversionsAreInverse() {
        val measuredPa = 100000.0
        val heightM = 105.0
        val seaLevelPa = HeightCalibrator.seaLevelFor(measuredPa, heightM)

        assertEquals(heightM, HeightCalibrator.heightFor(measuredPa, seaLevelPa), 0.001)
    }

    @Test
    fun invalidPressureDoesNotProduceAHeight() {
        assertTrue(HeightCalibrator.heightFor(Float.NaN.toDouble(), 101325.0).isNaN())
        assertTrue(HeightCalibrator.heightFor(100000.0, 0.0).isNaN())
    }
}
