import kotlin.math.sqrt
fun main()
{
    try
    {
        print("Введите k:")
        val k = readLine()!!.toDouble()
        print("Введите b:")
        val b = readLine()!!.toDouble()
        print("Введите a:")
        val a = readLine()!!.toDouble()
        print("Введите I:")
        val I = readLine()!!.toDouble()
        val D =k*k+4*a*b
        when {
            D<0->println("Нет точек")
            else -> {
                val x1 =(k+Math.sqrt(D))/(2*a)
                val y1 = k*x1+b
                val x2
            }
            }
        }

    catch(e:Exception)
    {

    }
}