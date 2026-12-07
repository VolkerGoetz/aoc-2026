import Day05.*

class Day05 {
    companion object {
        val testDataPart1 = "[9] [*9] [/2] [1->9] [oct] [bksp]".lines() to 4268
        val testDataPart2 = "[9] [*9] [/2] [1->9] [oct] [bksp]".lines() to 35332647
    }

    sealed class Button {
        abstract fun calculate(display: Int): Int
        fun calculateMax(display: Int) = calculate(display).let { if (it >= 10000) display else it }
        fun isNop(display: Int) = calculateMax(display) == display
    }

    data class Append(val number: Int) : Button() {
        override fun calculate(display: Int) = display * 10 + number
        override fun toString() = "Append($number)"
    }

    data class Multiply(val number: Int) : Button() {
        override fun calculate(display: Int) = number * display
        override fun toString() = "Multiply($number)"
    }

    data class Divide(val number: Int) : Button() {
        override fun calculate(display: Int) = display / number
        override fun toString() = "Divide($number)"
    }

    data class Replace(val from: Int, val to: Int) : Button() {
        override fun calculate(display: Int) = display.toString().replace(from.toString(), to.toString()).toInt()
        override fun toString() = "Replace($from -> $to)"
    }

    data object Oct : Button() {
        override fun calculate(display: Int) = display.toString(8).toInt()
        override fun toString() = "Oct()"
    }

    data object Bksp : Button() {
        override fun calculate(display: Int) = display / 10
        override fun toString() = "Bksp()"
    }

    data object Nil : Button() {
        override fun calculate(display: Int) = display
        override fun toString() = "Nil()"
    }
}


fun main() {
    fun List<Button>.calculate(start: Int = 0) = fold(start) { display, button -> button.calculate(display) }

    fun String.toButtonList(withNil: Boolean = false) = buildList {
        if (withNil) add(Nil)
        split(' ').map { it.removePrefix("[").removeSuffix("]") }.forEach { btnStr ->
            add(
                when {
                    btnStr == "oct" -> Oct
                    btnStr == "bksp" -> Bksp
                    btnStr.first() == '*' -> Multiply(btnStr.substring(1).toInt())
                    btnStr.first() == '/' -> Divide(btnStr.substring(1).toInt())
                    btnStr.contains("->") -> Replace(
                        btnStr.takeWhile { it.isDigit() }.toInt(),
                        btnStr.takeLastWhile { it.isDigit() }.toInt()
                    )

                    else -> Append(btnStr.toInt())
                }
            )
        }
    }

    fun part1(input: List<String>) = input.first().toButtonList(withNil = true).let { buttons ->
        buildList {
            for (b1 in buttons) {
                for (b2 in buttons) {
                    for (b3 in buttons) {
                        add(listOf(b1, b2, b3))
                    }
                }
            }
        }.map { it.calculate() }.distinct().sum().also { println(it) }
    }

    fun part2(input: List<String>): Int {
        val buttons = input.first().toButtonList()
        val seen = mutableSetOf<Int>()
        val queue = buildList {
            for (b in buttons) {
                if (!b.isNop(0)) add(b to 0)
            }
        }.toMutableList()

        while (queue.isNotEmpty()) {
            val (button, display) = queue.removeFirst()
            val newDisplay = button.calculateMax(display)
            if (newDisplay !in seen) {
                seen.add(newDisplay)
                for (b in buttons) {
                    if (!b.isNop(newDisplay)) queue.add(0, b to newDisplay)
                }
            }
        }

        seen.println()
        return seen.sum().also { println(it) }
    }

    // check(Day05.Nil().calculate(0) == 0)
    // check(Day05.Nil().calculate(11) == 11)
    //
    // check(Day05.Append(2).calculate(0) == 2)
    // check(Day05.Append(2).calculate(2) == 22)
    //
    // check(Day05.Multiply(11).calculate(0) == 0)
    // check(Day05.Multiply(11).calculate(123) == 1353)
    //
    // check(Day05.Divide(7).calculate(118) == 16)
    // check(Day05.Divide(7).calculate(16) == 2)
    // check(Day05.Divide(7).calculate(2) == 0)
    //
    // check(Day05.Replace(1, 8).calculate(101) == 808)
    // check(Day05.Replace(0, 8).calculate(0) == 8)
    //
    // check(Day05.Oct().calculate(123) == 173)
    // check(Day05.Oct().calculate(173) == 255)
    //
    // check(Day05.Bksp().calculate(26) == 2)
    // check(Day05.Bksp().calculate(2) == 0)
    // check(Day05.Bksp().calculate(0) == 0)

    check(part1(Day05.testDataPart1.first) == Day05.testDataPart1.second)
    check(part1(readInput("Day05")) == 16122)

    check(part2(Day05.testDataPart2.first) == Day05.testDataPart2.second)
    check(part2(readInput("Day05")) == 41730060)
}
