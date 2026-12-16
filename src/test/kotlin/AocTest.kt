import Day1.findMostCommonTriple
import kotlin.test.Test
import kotlin.test.assertEquals

class AocTest {
    @Test
    fun day1IsSolved() {
        val ids = listOf(
            57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76
        )

        val triple = findMostCommonTriple(ids)
        assertEquals(Triple(57, 43, 76), triple)
        assertEquals(186276, triple.first * triple.second * triple.third)
    }
}
