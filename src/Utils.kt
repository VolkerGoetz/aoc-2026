import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

fun String.replaceCharAt(index: Int, char: Char) =
    when {
        index in 0..lastIndex -> substring(0, index) + char + substring(index + 1)
        else -> throw IllegalArgumentException("Index $index is out of bounds")
    }

fun Int.ceilDiv(other: Int): Int = this / other + if (this.rem(other) == 0) 0 else 1
