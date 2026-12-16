object Day1 : Puzzle {
    override val day = 1
    override val name = "Dusty Shed"

    override fun solve() {
        TODO("Not yet implemented")
    }

    internal fun findMostCommonTriple(input: List<Int>): Triple<Int, Int, Int> {
        val m = hashMapOf<Int, Int>()

        input.forEach { m.merge(it, 1, Int::plus) }
        val entries = m.entries.sortedByDescending { it.value }

        return Triple(entries[0].key, entries[1].key, entries[2].key)
    }
}
