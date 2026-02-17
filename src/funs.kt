import java.nio.channels.InterruptedByTimeoutException
import java.util.Scanner
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.sqrt

fun main() {
    // 21
//    fun SumRange(A: Int, B: Int): Int{
//        if (A > B) return 0
//        var C = 0
//        for(i in A .. B){
//            C += i
//        }
//        var c = readln().toInt()
//        if(B > c) return C
//        for(i in B .. c){
//            C+=i
//        }
//        return C
//    }
    // 22
//    fun calc(a: Double, b: Double, op: Int): Double {
//        return when (op) {
//            1 -> a - b
//            2 -> a * b
//            3 -> a / b
//            else -> a + b
//        }
//    }
//
//    fun main() {
//        val a = readln().toDouble()
//        val b = readln().toDouble()
//
//        val n1 = readln().toInt()
//        val n2 = readln().toInt()
//        val n3 = readln().toInt()
//
//        println(calc(a, b, n1))
//        println(calc(a, b, n2))
//        println(calc(a, b, n3))
//    }
    // 23
//    fun Quater(x: Int, y: Int): Int{
//        return when {
//            x > 0 && y > 0 -> 1
//            x < 0 && y > 0 -> 2
//            x < 0 && y < 0 -> 3
//            else -> 4
//        }
//    }
//    println(Quater(readln().toInt(), readln().toInt()))
    // 24
//    fun isEven(k: Int): Boolean {
//        return k % 2 == 0
//    }
//
//    fun NuM() {
//        val number = readln().toInt()
//        println(isEven(number))
//    }
//    NuM()

// 17 array
//    val input = Scanner(System.`in`)
//    val n = input.nextInt()
//    val a = IntArray(n){input.nextInt()}
//
//    var sleva = 0
//    var sprava = n - 1
//
//    while (sleva < sprava){
//        if(sleva + 1 <= sprava){
//            print("${a[sleva]} ${a[sleva + 1]} ")
//        }
//        if(sprava - 1 > sleva){
//            print("${a[sprava]} ${a[sprava - 1]} ")
//        }
//        sleva += 2
//        sprava -= 2
//    }
//    if(sprava == sleva){
//        print(a[sleva])
//    }

// 25
    // 18
//    var s = 0
//    val a = IntArray(10) { readln().toInt() }
//    for (i in 0 .. 9) {
//        if (a[i] < a[9]) {
//            print(a[i])
//            s++
//        }
//    }
//    if (s == 0) {
//        print(0)
//    }
//
//}
    // 19
//    var s = 0
//    val a = IntArray(10) { readln().toInt() }
//    for (i in 0 .. 9) {
//        if (a[1] < a[i] && a[i] < a[9]) {
//            print(a[i])
//            s++
//        }
//    }
//    if (s == 0) {
//        print(0)
//    }
    // 20
//    var s = 0
//    val k = readln().toInt()
//    val l = readln().toInt()
//
//    val n = readln().toInt()
//    val a = IntArray(n){ readln().toInt() }
//        for( i in k .. l){
//            s += a[i]
//        }
//    print(s)


    // 21
//    var s = 0
//    var count = 0
//    val k = readln().toInt()
//    val l = readln().toInt()
//
//    val n = readln().toInt()
//    val a = IntArray(n){ readln().toInt() }
//    for( i in k .. l){
//        s += a[i]
//        count++
//    }
//    print(s / count)
    // 22
//    var s = 0
//    var count = 0
//    val k = readln().toInt()
//    val l = readln().toInt()
//
//    val n = readln().toInt()
//    val a = IntArray(n){ readln().toInt() }
//    for( i in 1 .. n){
//        s += a[i]
//        count++
//    }
//    print(s - a[k] - a[l])
    // 23
//    var s = 0
//    var count = 0
//    val k = readln().toInt()
//    val l = readln().toInt()
//
//    val n = readln().toInt()
//    val a = IntArray(n){ readln().toInt() }
//    for( i in 1 .. n){
//        s += a[i]
//        count++
//    }
//    print((s - a[k] - a[l]) / count)
    // 24
//    val inp = Scanner(System.`in`)
//    val n = inp.nextInt()
//    val array = IntArray(n){ inp.nextInt() }
//
//    var d = array[1] - array[0]
//
//    for(i in 2 until n){
//        if(d != array[i] - array[i - 1]){
//            d = 0; break
//        }
//    }
//    println(d)
    // 26
//    val n = inp.nextInt()
//    val array = IntArray(n){ inp.nextInt() }
//    for(i in 1 until n){
//        if(array[i] % 2 == array[i - 1] % 2){
//            print(i)
//            return
//        }
//    }
//    print(0)
    // 28
//    val n = readln().toInt()
//    val array = IntArray(n){ readln().toInt() }
//    var min = Int.MAX_VALUE
//    for (i in 0 until n){
//        if(array[i] < min) min = array[i]
//    }
    // 29
//    print(min)
//    val n = readln().toInt()
//    val array = IntArray(n){ readln().toInt() }
//    var max = Int.MIN_VALUE
//    for (i in 0 until n){
//        if(array[i] > max) max = array[i]
//    }
//    print(max)
    // 30
//    var s = 0
//    val n = readln().toInt()
//    val array = IntArray(n){ readln().toInt() }
//    for(i in 0 until n - 1){
//        if(array[i] > array[i + 1])
//            s++
//
//    }
//    val arraySorted = IntArray(s)
//    var index = 0
//    for(i in 0 until n - 1){
//        if(array[i] > array[i + 1]) {
//            arraySorted[index] = array[i]
//            index++
//        }
//    }
//    arraySorted.sorted()
//    for(i in 0 until s){
//        print("${arraySorted[i]} ")
//    }
// 31
//    var s = 0
//    val n = readln().toInt()
//    val array = IntArray(n){ readln().toInt() }
//    for(i in 1 until n){
//        if(array[i - 1] < array[i])
//            s++
//
//    }
//    val arraySorted = IntArray(s)
//    var index = 0
//    for(i in 1 until n){
//        if(array[i - 1] < array[i]) {
//            arraySorted[index] = array[i]
//            index++
//        }
//    }
//    arraySorted.sorted()
//    for(i in 0 until s){
//        print("${arraySorted[i]} ")
//    }
    // 33
//    val n = readln().toInt()
//    var loc = 0
//    val array = IntArray(n) { readln().toInt() }
//    for (i in 1 until n - 1) {
//        if (array[i - 1] > array[i] && array[i + 1] > array[i])
//            loc = array[i]
//    }
//    print(loc)
    // 32
//    val n = readln().toInt()
//    var loc = 0
//    val array = IntArray(n) { readln().toInt() }
//    for (i in 1 until n - 1) {
//        if (array[i - 1] > array[i] && array[i + 1] > array[i])
//            loc = array[i]
//            break
//    }
//    print(loc)
    // 34
//    val n = readln().toInt()
//    val array = IntArray(n){ readln().toInt() }
//    var max = Int.MIN_VALUE
//    for (i in 1 until n - 1) {
//        if (array[i] < array[i - 1] && array[i] < array[i + 1] && max < array[i]) {
//            max = array[i]
//        }
//    }
//    println(max)
    /*var s = 0
    for (i in 1 until n - 1) {
        if (array[i - 1] > array[i] && array[i + 1] > array[i])
            s++
    }
    var index = 0
    val arrayloc = IntArray(s)
    for (i in 1 until n - 1) {
        if (array[i - 1] > array[i] && array[i + 1] > array[i])
            arrayloc[index] = array[i]
            index++
    }
    var max = Int.MIN_VALUE
    for(i in 0 until arrayloc.size){
        if(arrayloc[i] > max)
            max = arrayloc[i]
    }
    print(max)*/
    // 36
    /*val n = readln().toInt()
    var max = Int.MIN_VALUE
    val a = IntArray(n) { readln().toInt() }
    for(i in 1 until n - 1){
        val lma = a[i] > a[i + 1] && a[i] > a[i - 1]
        val lmi = a[i] < a[i + 1] && a[i] < a[i - 1]
        if(!(lma || lmi)  && a[i] > max){
            max = a[i]
        }
    }*/
    // 37
//    var monoton = false
//    var c = 0
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for(i in 0 until n - 1) {
//        if(a[i] < a[i + 1]){
//            monoton = true
//        }else{
//            if(monoton)c++
//            monoton = false
//        }
//    }
//        if(monoton)c++
//        println(c)
    //38
//    var monoton = false
//    var c = 0
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for(i in 0 until n - 1) {
//        if(a[i] > a[i + 1]){
//            monoton = true
//        }else{
//            if(monoton)c++
//            monoton = false
//        }
//    }
//        if(monoton)c++
//        println(c)
    //39
//    var c = 0
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var decrease = 0
//    var increase = 0
//    for(i in 0 until n - 1){
//        if(a[i] < a[i + 1]){
//            decrease++
//            if(increase > 0){
//                increase = 0
//                c++
//            }
//        }
//        if(a[i] > a[i + 1]){
//            increase++
//            if(decrease > 0){
//                decrease = 0
//                c++
//            }
//        }
//    }
//    if(increase > 0 || decrease > 0) c++
//    println(c)
    // 40
//    var min = Int.MAX_VALUE
//    val n = readln().toInt()
//    val r = readln().toInt()
//    val array = IntArray(n){readln().toInt()}
//    //5  34 23 12 27 45    30
//    var otv = 0
//    for(i in 0 until n){
//        if(abs(array[i] - r) < min){
//            min = abs(array[i] - r)
//            otv = array[i]
//        }
//    }
//    print("$min  $otv")
    // 41
//    var a1 = 0
//    var a2 = 0
//    val n = readln().toInt()
//    val array = IntArray(n){readln().toInt()}
//    var max = Int.MIN_VALUE
//    for(i in 0 until n - 1){
//        if(array[i] + array[i+1] > max){
//            max = array[i] + array[i+1]
//            a1 = array[i]
//            a2 = array[i+1]
//        }
//    }
//    print(a1)
//    print(a2)
    // 42
//    var a1 = 0
//    var a2 = 0
//    var r = readln().toInt()
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var min = Int.MAX_VALUE
//
//    for(i in 0 until n - 1){
//        var a3 = a[i] + a[i+1]
//        if(abs(a3 - r) < min){
//            min = abs(a3 - r)
//            a1 = a[i]
//            a2 = a[i+1]
//        }
//    }
//    println("$a1 $a2")
    // 43
//    var c = 1
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for(i in 0 until n - 1){
//        if (a[i] != a[i+1]) c++
//    }
//    print(c)
    // 44
//    val n = readln().toInt()
//    val array = IntArray(n){readln().toInt()}
//    for(i in 0 until n){
//        for(j in i + 1 until n){
//            if(array[i] == array[j]){
//                print(i)
//                print(j)
//                print(array[i])
//                print(array[j])
//            }
//        }
//    }
    // 45
//    var s1 = 0
//    var s2 = 0
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var min = Int.MAX_VALUE
//    for (i in 0 until n){
//        for(j in i + 1 until n){
//            if (abs(a[i] - a[j]) < min){
//                min = abs(a[i] - a[j])
//                s1 = i
//                s2 = j
//            }
//        }
//    }
//    print(s1)
//    print(s2)
    // 46
//    var s1 = 0
//    var s2 = 0
//    var min = Int.MAX_VALUE
//    val r = readln().toInt()
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for(i in 0 until n){
//        for(j in i + 1 until n){
//            if(a[i] + a[j] < min){
//                min = a[i] + a[j]
//                s1 = i
//                s2 = j
//            }
//        }
//    }
//    print(s1)
//    print(s2)
    // 47
//    val m = mutableListOf<Int>()
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for(i in 0 until n){
//            if (!m.contains(a[i])) m.add(a[i])
//        }
//    print(m.size)
//}
    // 48
//    val n = readln().toInt()
//    val a = IntArray(n) { readln().toInt() }
//    var maxCount = Int.MIN_VALUE
//    for (i in 0 until n){
//        var count = 1
//        for (j in i + 1 until n){
//            if (a[i] == a[j]) count++
//        }
//        if (maxCount < count) maxCount = count
//    }
//    print(maxCount)
    // 49
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    for (i in 0 until n){
//       if(a[i] > n || a[i] < 1){
//           println(i)
//           return
//       }
//        for(j in i + 1 until n){
//            if (a[i] == a[j])
//                println(j)
//        }
//    }
//    println(0)
    // 50
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var counter = 0
//    for (i in 1 until n - 1){
//        if (a[i] > a[i + 1]){
//            counter++
//        }
//    }
//    println(counter)
    // 51
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n){readln().toInt()}
//    for (i in 0 until n){
//        var c = a[i]
//        a[i] = b[i]
//        b[i] = c
//    }
//    for (i in 0 until n){
//
//        println("${a[i]}")
//    }
//    for (i in 0 until n){
//
//        println("${b[i]}")
//    }
    // 52
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n)
//    for (i in 0 until n){
//        if (a[i] < 5 ){
//            b[i] = a[i] * 2
//        }else{
//            b[i] = a[i] / 2
//        }
//    }
//    for (i in 0 until n){
//
//        println("${b[i]}")
//    }
    // 53
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n){readln().toInt()}
//    var s = n
//    for (i in 0 until n){
//        if(a[i] == b[i]){
//            s--
//        }
//    }
//    val c = IntArray(s)
//    for (i in 0 until n){
//        if (a[i] > b[i]) {
//            c[i] = a[i]
//        }else{
//            c[i] = b[i]                                                                                                  ]
//        }
//    }
    // 54
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var s = 0
//    for (i in 0 until n){
//        if (a[i] % 2 == 0) s++
//    }
//    val b = IntArray(s)
//    var c = 0
//    for (i in 0 until n){
//        if (a[i] % 2 == 0){
//            b[c] = a[i]
//            c++
//        }
//    }
//    for (i in b){
//        println("$i ")
//    }
    // 55
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var s = 0
//    for (i in 1 until n step 2){
//        s++
//    }
//    print(s)
//    val b = IntArray(s)
//    var c = 0
//    for (i in 1 until n step 2) {
//        b[c] = a[i]
//        c++
//    }
//    for (i in 0 until s){
//
//        println("${b[i]}")
//    }
    // 56
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    var s = 0
//    for (i in 3 until n step 3){
//        s++
//    }
//    print(s)
//    val b = IntArray(s)
//    var c = 0
//    for (i in 3 until n step 3) {
//        b[c] = a[i]
//        c++
//    }
//    for (i in 3 until 3){
//
//        println("${b[i]}")
//    }
    // 57
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n)
//    var c = 0
//    for (i in 0 until n) {
//        if(a[i] % 2 == 0) {
//            b[c] = a[i]
//            c++
//        }
//    }
//    for (i in 0 until n){
//        if (a[i] % 2 == 1){
//            b[c] = a[i]
//            c++
//        }
//    }
//    for (i in 0 until n){
//        println("${b[i]}")
//    }
    // 1 2 3 4 5 6 7 8 9 10
    // 2 4 6 8 10 1 3 5 7 9
    // 58
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n)
//    b[0] = a[0]
//    for(i in 1 until n){
//        b[i] = a[i] + a[i - 1]
//        a[i] = b[i]
//    }
//    for(i in b){
//        print("$i ")
//    }
    // 59
//    val n = readln().toInt()
//    val a = IntArray(n){readln().toInt()}
//    val b = IntArray(n)
//    var c = 2
//    b[0] = a[0]
//    for(i in 1 until n){
//        b[i] = (a[i] + a[i - 1]) / c
//        a[i] = a[i] + a[i - 1]
//        c++
//    }
//    for(i in b){
//        print("$i ")
//    }
    // 63
//    val a = IntArray(5){readln().toInt()}
//    val b = IntArray(5){readln().toInt()}
//    val c = IntArray(10)
//    for(i in 0 until 5){
//        c[i] = a[i]
//    }
//    var s = 0
//    for(i in 5 until 10){
//        c[i] = b[s]
//        s++
//    }
//    c.sort()
//    for(i in c){
//        print(i)
//    }
    // 65

    val inp = Scanner(System.`in`)
//    val n = inp.nextInt()
//    val a = IntArray(n){inp.nextInt()}
//    val k = inp.nextInt()
//    for(i in 0 until n){
//        if(i != k)
//            a[i] += a[k]
//    }
//    a[k] += a[k]
//
//    for(i in a) print("$i ")
    // 66
//    val n = inp.nextInt()
//    val a = IntArray(n){inp.nextInt()}
//    var s = 0
//    for (i in 0 until n){
//        if(a[i] % 2 == 0){
//            s = a[i]
//        }
//        break
//    }
//    for(i in 0 until n){
//        if (a[i] % 2 == 0){
//            a[i] = s
//        }
//    }
//    for (i in a){
//        print("$i ")
//    }
    // 67 SIX SEVENNNN!!!!!!!
class cat(){
    val name = ""
}




















































}