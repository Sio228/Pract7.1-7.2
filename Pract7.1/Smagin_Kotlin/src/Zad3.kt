fun main ()
{
    try {
        print("Введите первый член:")
        val firstnumber = readLine()!!.toDouble()
        print("Введите знаменатель:")
        val znam = readLine()!!.toDouble()
        print("Введите номер k:")
        val k = readLine()!!.toInt()
        print("Введите номер p:")
        val p = readLine()!!.toInt()
        val sum = if (znam==1.0){
            firstnumber*(p-k+1)
        }
        else{
            firstnumber*Math.pow(znam,(k-1).toDouble())*(1-Math.pow(znam,(p-k+1).toDouble()))/(1-znam)
        }
         println("Сумма: %.2f".format(sum))
    }
    catch(e:Exception)
    {
       print("Ошибка")
    }
}