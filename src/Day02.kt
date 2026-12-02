class Day02 {
    enum class WayPoints {
        r, o, y, g, b, v
    }
}

fun main() {
    val startPoint = Day02.WayPoints.r
    fun Char.toWaypoint() = Day02.WayPoints.valueOf(this.toString())

    val distances = buildMap {
        Day02.WayPoints.entries.forEachIndexed { startIndex, start ->
            Day02.WayPoints.entries.forEachIndexed { endIndex, end ->
                put(
                    start to end,
                    if (startIndex < endIndex) endIndex - startIndex else endIndex - startIndex + Day02.WayPoints.entries.size
                )
            }
        }
    }

    fun List<Day02.WayPoints>.measureWaypoints() =
        buildList {
            add(startPoint)
            addAll(this@measureWaypoints)
        }.windowed(2)
            .sumOf { distances.getValue(it[0] to it[1]) }
            .also { it.println() }

    fun part1(input: List<String>) =
        input[0].map { it.toWaypoint() }.measureWaypoints()

    fun part2(input: List<String>) =
        buildList {
            val colorCounts = input[0]
                .map { it.toWaypoint() }
                .groupingBy { it }
                .eachCount()
                .toMutableMap()

            var current = startPoint
            while (colorCounts.isNotEmpty()) {
                current = colorCounts.keys.maxBy { color -> distances.getValue(current to color) }
                addAll(generateSequence { current }.take(colorCounts.getValue(current)))
                colorCounts.remove(current)
            }
        }.measureWaypoints()

    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)
    check(part1(readInput("Day02")) == 3840)

    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)
    check(part2(readInput("Day02")) == 6493)
}
