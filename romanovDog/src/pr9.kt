fun main()
{
    var largeDogArray = Array(3) {i -> Large()}

    for (i in 0..2)
    {
        println("1 - маленькая собака, 2 - большая собака")
        var num = readln().toInt()
        when(num)
        {
            1 ->
            {
                var smallDogArray = Array(3) {i -> Small()}
                println("Введите имя")

            }
        }
    }
}