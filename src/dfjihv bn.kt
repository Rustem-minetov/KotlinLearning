fun main() {
    var a = readln().toInt()
    var b =readln().toInt()
    val anew = a
    val bnew = b
    while (a != 0) {
        val temp =a
        a = b % a
        b = temp
    }
    println(b)

    val ans = anew * bnew / b
    println(ans)
}