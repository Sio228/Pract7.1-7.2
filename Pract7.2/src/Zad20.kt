import kotlin.math.sqrt

fun main()
{
    try
    {
        print("Введите a:")
        val a = readLine()!!.toDouble()
        val f1 = when {
            a < - 1 -> 0.0
            a <= 0 -> a + 1.0
            a <= 1 -> 1.0 - a
            else -> 0.0

        }
        val f2 = when {
            a < - 1 -> 0.0
            a > 1 ->0.0
            else -> kotlin.math.sqrt(1.0 - a*a)

        }

        println("График 1: f($a) = $f1")
        println("График 2: f($a) = $f2")
    }
    catch (e:Exception)
    {
        print("Ошибка")
    }
}