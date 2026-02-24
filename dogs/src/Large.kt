class Large : Dog(name = "",breedName = "", age = 0, furColor = "", weight = 0, character = "", height = 0)
{

    fun IsHealthy() : Boolean
    {
        if (weight in 11..45 && height in 40..65)
        {
            return true
        }
        else return false
    }


    fun IsMediumHeight(): Boolean {
        if (height in 40..60)
            return true
        else return false
    }

    fun InfoLarge(dog: Large) {
        println("----------------------------------------------------------------")
        println("Информация о большой собаке")
        println("Имя: $name, Порода: $breedName, Возраст: $age, Цвет шерсти: $furColor, Вес: $weight, Рост: $height Характер: $character ")

        if (dog.IsMediumHeight())
        {
            println("Собака средняя")
        }
        else println("Собака большая")


        if (dog.IsHealthy())
        {
            println("Собака здорова")
        }
        else println("Собака нездорова")
        println("----------------------------------------------------------------")
    }




}