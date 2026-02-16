import kotlin.math.sqrt
fun main()
{
    try
    {
        print("Введите x:")
        val x = readln()!!.toDouble()
        print("Введите y:")
        val y = readln()!!.toDouble()
        val sqrt = sqrt(x+ sqrt((x*x)+(4*(y*y))))
        if (sqrt>=0) {println("Корень:$sqrt")}
        else
        {
            println("Корень отрицательный")
        }

    }
    catch (e:Exception)
    {
        println("Ошибка")
    }
}