import kotlin.math.sqrt

fun main() {
    // 20
//    var n = readln().toInt()
//    var two = false
//    while (n > 0) {
//        if (n % 10 == 2) {
//            two = true
//            break
//        }
//        n /= 10
//    }
//    if (two) {
//        print("2 sani bar")
//    } else {
//        print("2 sani joq")
//    }

    //21
//    var n = readln().toInt()
//    var taq = false
//
//    while (n > 0) {
//        if (n % 2 == 1) {
//            taq = true
//            break
//        }
//        n /= 10
//    }
//    if (taq) {
//        print("Taq san bar")
//    } else {
//        println("Taq san joq")
//    }

// 22
//    var n = readln().toInt()
//    var tub = true
//
//    if (n <= 1) {
//        print("tub san bola almaydi")
//    } else {
//        var m = sqrt(n.toDouble()).toInt() + 1
//        var i = 2
//        while (n > i) {
//            if (n % i == 0) {
//                tub = false
//                break
//            }
//            i++
//        }
//        if (tub) {
//            println("Tub san")
//        } else {
//            print("Tub san emes")
//        }
//    }

    //23
    var a = readln().toInt()
    var b = readln().toInt()

    val aNew = a
    val bNew = b

    while(a != 0){
        val temp = a
        a = b % a
        b = temp

        println("$a, $b")
    }
    println(b)

    val ans = aNew * bNew / b

    println(ans)

    // a * b = ekue * ekub

    //12 * 18 = 36 * 6


// 24
//    var n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1 + f2
//    while (n > f) {
//        f1 = f2
//        f2 = f
//        f = f1 + f2
//    }
//    if (f == n) {
//        print("bar")
//    } else {
//        println("joq")
//    }

// 25
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1 + f2
//    while (n >= f) {
//        println(f)
//        f1 = f2
//        f2 = f
//        f = f1 + f2
//    }
//    println("last = $f")

// 26
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1 + f2
//    while (n >= f) {
//        println(f)
//        f1 = f2
//        f2 = f
//        f = f1 + f2
//    }
//    println("Before ${f - f1}")
//    println("Last ${f + f2}")

    // 27
//    val n = readln().toInt()
//    var f1 = 1                       // -> f1 f2 ham f bar sol ushun count basta 3 ten baslanadi
//    var f2 = 1                        // eger 2 san bolganda 2 dan baslanatugin edi
//    var f = f1 + f2
//    var count = 3
//    while (n > f) {
//        println(f)
//        f1 = f2
//        f2 = f
//        f = f1 + f2
//        count++
//    }
//    println("Number = $count")





// 30
//    var a = readln().toInt()
//    var b =readln().toInt()
//    val c = readln().toInt()
//    var count1 = 0
//    var count2 = 0
//    if(a > c && b > c) {
//        while (a >= c) {
//            a -= c
//            count1++
//        }
//        while (b >= c) {
//            b -= c
//            count2++
//        }
//        var s = 0
//        for (i in 1..count1) {
//            s += count2
//        }
//        println(s)
//    }else{
//        println("No place")
//    }







}