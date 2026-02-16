fun main()
{
    try {
        print("Введите x1:")
        val x1 = readLine()!!.toDouble()
        print("Введите y1:")
        val y1 = readLine()!!.toDouble()
        print("Введите x2:")
        val x2 = readLine()!!.toDouble()
        print("Введите y2:")
        val y2 = readLine()!!.toDouble()
        val x = when
        {
         x1>0&&x2>0->minOf(x1,x2)
            else ->0.0
        }
        val y= when {
            y1>0&&y2>0->minOf(y1,y2)
            else ->0.0

        }
        val area= x*y
        println("Площадь: $area")
        }

    catch(e:Exception)
    {
        println("Ошибка")
    }
}