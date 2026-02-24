class Small : Dog(name = "",breedName = "", age = 0, furColor = "", weight = 0, character = "", height = 0)
{
    fun IsTinyHeight(): Boolean {
        if (height in 1..30)
            return true
        else return false
    }



    fun IsHealthy() : Boolean
    {
        if (weight in 2..10 && height in 15..39)
        {
            return true
        }
        else return false
    }

    fun InfoSmall(dog: Small) {
        println("----------------------------------------------------------------")
        println("Информация о маленькой собаке")
        println("Имя: $name, Порода: $breedName, Возраст: $age, Цвет шерсти: $furColor, Вес: $weight, Рост: $height Характер: $character ")
        if (dog.IsTinyHeight()) {
            println("Собака миниатюрная")
        }
        else println("Собака маленькая")

        if (dog.IsHealthy()) {
            println("Собака здорова")
        } else println("Собака нездорова")
        println("----------------------------------------------------------------")
    }
}




