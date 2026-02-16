import kotlin.math.sqrt

fun main()
{
    try {
        print("Введите сторону a:")
        val a = readLine()!!.toDouble()
        if (a<=0)
        {
            println("Число должно быть не отрицательным")
        }
        print("Введите сторону b:")
        val b = readLine()!!.toDouble()
        if (b<=0)
        {
            println("Число должно быть не отрицательным")
        }
        print("Введите сторону с:")
        val c = readLine()!!.toDouble()
        if (c<=0)
        {
            println("Число должно быть не отрицательным")
        }
        val p = (a+b+c)/2
        val bi = 2*(sqrt(b*c*p*(p-a)))/b+c
        val mid = (1/2)*sqrt((2*b*b)*(2*c*c)-(a*a))
        val h = (2/a)*sqrt(p*(p-a)*(p-b)*(p-c))
        println("Высота а:$h")

        println("Медиана к стороне а:$mid")

        println("Биссектриса угла а:$bi")

    }
    catch (e:Exception)
    {
        println("Ошибка")
    }
}