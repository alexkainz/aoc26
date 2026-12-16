const val GREEN = "\u001b[32m"
const val RESET = "\u001b[0m"

fun main() {
    println(
        """
${GREEN}Advent of Code
   var y=2026;"""
    )

    Puzzle::class.sealedSubclasses
        .mapNotNull { it.objectInstance }
        .forEach {
            println("${RESET}\n--- Day ${it.day}: ${it.name} ---")

            it.solve()
        }
}
