class Day04 {
    companion object {
        val testDataPart1 = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent().lines() to 16

        val testDataPart2 = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent().lines() to 16
    }
}

fun main() {
    val colors = "roygbv"

    fun String.canProduce(barcode: String) =
        repeat(barcode.length.ceilDiv(this.length))
            .zip(barcode)
            .all { (i, b) -> i == b || b == '?' }

    fun String.couldProduce(barcode: String) =
        repeat(barcode.length.ceilDiv(this.length))
            .zip(barcode)
            .all { (i, b) -> i == b || b == '?' || i == '?' }

    fun solveSingleBarcode(barcode: String): Int {
        val queue = buildList {
            for (length in 1..<barcode.length) {
                if (barcode.substring(0, length).couldProduce(barcode)) {
                    add(barcode.substring(0, length) to 0)
                }
            }
        }.toMutableList()

        var minLength = barcode.length
        while (queue.isNotEmpty() && minLength > 1) {
            val (instructionPrefix, idx) = queue.removeFirst()
            if (instructionPrefix.length < minLength) {
                if (idx <= instructionPrefix.lastIndex) {
                    if (instructionPrefix[idx] == '?') {
                        colors.map { c -> instructionPrefix.replaceCharAt(idx, c) }
                            .filter { instr -> instr.couldProduce(barcode) }
                            .forEach { queue.add(0, it to idx + 1) }
                    } else {
                        queue.add(0, instructionPrefix to idx + 1)
                    }
                } else {
                    if (instructionPrefix.canProduce(barcode)) {
                        minLength = instructionPrefix.length
                        // println("new producer $instructionPrefix @ length ${instructionPrefix.length}")
                    }
                }
            }
        }
        queue.removeAll { (_, length) -> length >= minLength }

        return minLength
    }

    fun part1(input: List<String>) =
        input.sumOf { solveSingleBarcode(it) }.also { it.println() }

    fun part2(input: List<String>) =
        solveSingleBarcode(input.joinToString("")).also { it.println() }

    // check("rgb".canProduce("rgbrgbrgbr"))
    // check("vr".canProduce("?rv"))
    // check("ovyvo".canProduce("o??v???y"))
    // check("bvbg".canProduce("??bg?v??"))
    // check("b".canProduce("??b?????"))
    // check("r".canProduce("???"))

    // check(solveSingleBarcode("rgbrgbrgbr") == 3)
    // check(solveSingleBarcode("?rv") == 2)
    // check(solveSingleBarcode("o??v???y") == 5)
    // check(solveSingleBarcode("??bg?v??") == 4)
    // check(solveSingleBarcode("??b?????") == 1)
    // check(solveSingleBarcode("???") == 1)
    check(part1(Day04.testDataPart1.first) == Day04.testDataPart1.second)
    check(part1(readInput("Day04")) == 7968)

    // solveSingleBarcode(Day04.testDataPart2.first.joinToString(""))
    check(part2(Day04.testDataPart2.first) == Day04.testDataPart2.second)
    check(part2(readInput("Day04")) == 1978)
}
