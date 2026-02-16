import kotlin.math.sqrt
import kotlin.math.PI
fun main()
{
    try
    {
        print("Введите R")
        val R = readLine()!!.toDouble()
        print("Введите r")
        val r = readLine()!!.toDouble()
        print("Введите h")
        val h = readLine()!!.toDouble()
        val I =sqrt(h*h+(R-r)*(R-r))
        val S = Math.PI*I*(R+r)*I+Math.PI*(R*R+r*r)
        val V = Math.PI*h*(R*R+r*r+R*r)/3

        println("Образующая I = $I")
        println("Площадь S = $S")
        println("Объем V = $V")


    }
    catch (e:Exception)
    {
        print("Ошибка")
    }
}