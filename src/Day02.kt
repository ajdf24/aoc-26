val pattern = "roygbv"
val priority = listOf('r', 'v', 'b', 'g', 'y', 'o')
fun main() {
    fun part1(input: List<String>): Int {
        return input[0].fold(0) { currentIndex, nextColor ->
            val currentPatternIndex = currentIndex % pattern.length
            val nextDistance = (
                    pattern.indexOf(nextColor) - currentPatternIndex + pattern.length
                    ) % pattern.length

            currentIndex + if (nextDistance == 0) pattern.length else nextDistance
        }
    }

    fun part2(input: List<String>): Int {
        val sorted = input[0].toList()
            .sortedBy { priority.indexOf(it) }
            .joinToString("")
        return part1(listOf(sorted))
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
//    check(part1(testInput) == 16)
    check(part2(testInput) == 32)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}