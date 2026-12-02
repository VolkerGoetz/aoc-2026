fun main() {
    fun List<String>.calculate(selector: (List<Pair<Int, Int>>).() -> List<Pair<Int, Int>>) =
        map { s -> s.toInt() }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedBy { (_, count) -> count }
            .selector()
            .map { it.first }
            .reduce { a, b -> a * b }
            .also { it.println() }

    fun part1(input: List<String>) = input.calculate { takeLast(3) }

    fun part2(input: List<String>) = input.calculate { take(3) }

    check(part1(readInput("Day01.test")) == 186276)
    check(part1(readInput("Day01")) == 236505828)

    check(part2(readInput("Day01.test")) == 193050)
    check(part2(readInput("Day01")) == 275757876)
}
