import utils.Direction
import utils.Grid
import utils.Point
import utils.plus

class Day03 {
    companion object {
        val testDataPart1_1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent().lines() to 1

        val testDataPart1_2 = """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent().lines() to 1

        val testDataPart1_3 = """
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent().lines() to 1

        val testDataPart1_4 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent().lines() to 1

        val testDataPart1_5 = """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent().lines() to 2

        val testDataPart1_6 = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent().lines() to 2

        val testDataPart1_7 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent().lines() to 2

        val testDataPart1_8 = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent().lines() to 2

        val testDataPart1_9 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent().lines() to 5

        val testDataPart1_10 = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent().lines() to 30

        val allTestDataPart1 = listOf(
            testDataPart1_1,
            testDataPart1_2,
            testDataPart1_3,
            testDataPart1_4,
            testDataPart1_5,
            testDataPart1_6,
            testDataPart1_7,
            testDataPart1_8,
            testDataPart1_9,
            testDataPart1_10
        )

        val testDataPart2_1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent().lines() to 1

        val testDataPart2_2 = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent().lines() to 1

        val testDataPart2_3 = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent().lines() to 1

        val testDataPart2_4 = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent().lines() to 1

        val testDataPart2_5 = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent().lines() to 6

        val testDataPart2_6 = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent().lines() to 6

        val testDataPart2_7 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent().lines() to 5

        val testDataPart2_8 = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent().lines() to 196

        val allTestDataPart2 = listOf(
            testDataPart2_1,
            testDataPart2_2,
            testDataPart2_3,
            testDataPart2_4,
            testDataPart2_5,
            testDataPart2_6,
            testDataPart2_7,
            testDataPart2_8,
        )
    }
}

fun main() {
    class Forest(lines: List<String>) : Grid<Boolean>(lines, { c ->
        when (c) {
            '#' -> true
            '.' -> false
            else -> throw IllegalArgumentException("Wrong character: $c")
        }
    }) {
        init {
            assert(gridSize.x == gridSize.y) { "Forest is not a square" }
        }

        val allTrees by lazy {
            allEntries
                .filter { e -> e.second }
                .map { e -> e.first }
                .toSet()
        }

        fun printGrid() = printGrid { if (it) '#' else '.' }
    }

    class GridSquare(val tl: Point, val tr: Point) {
        val br = Point(tr.x, tl.y + (tr.x - tl.x))
        val bl = Point(tl.x, br.y)
        val edges by lazy { listOf(tl, tr, br, bl) }
    }

    fun part1(input: List<String>): Int {
        val forest = Forest(input)
        var sum = 0
        forest.allTrees.forEach { tl ->
            val candidates = forest.allTrees.filter { it.x > tl.x && it.y == tl.y }
            sum += candidates.map { tr -> GridSquare(tl, tr) }
                .filter { forest.allTrees.containsAll(it.edges) }
                .count()
        }

        sum.println()
        return sum
    }

    fun part2(input: List<String>): Int {
        val forest = Forest(input)
        var sum = 0
        forest.allTrees.forEach { tl ->
            val candidates = forest.allTrees.filter {
                it.x > tl.x && it.y >= tl.y
            }

            candidates.forEach { tr ->
                val dx = tr.x - tl.x
                val dy = tr.y - tl.y

                val br = tr + Direction(-dy, dx)
                val bl = br + Direction(-dx, -dy)
                if (forest.allTrees.containsAll(listOf(br, bl))) {
                    ++sum
                }
            }
        }
        sum.println()
        return sum
    }

    Day03.allTestDataPart1.forEachIndexed { index, it ->
        println("---------------- Part 1 - Test ${index + 1}")
        check(part1(it.first) == it.second) { "${index + 1} should be ${it.second}" }
    }
    check(part1(readInput("Day03")) == 347)

    Day03.allTestDataPart2.forEachIndexed { index, it ->
        println("---------------- Part 2 - Test ${index + 1}")
        check(part2(it.first) == it.second) { "${index + 1} should be ${it.second}" }
    }
    check(part2(readInput("Day03")) == 1579)
}


