open class Dog constructor(var name : String,var breedName: String,var age: Int,var furColor: String,var weight: Int,var character: String, var height: Int)
{
    open fun Info()
    {
        println("----------------------------------------------------------------")
        println("Имя: $name, Порода: $breedName, Возраст: $age, Цвет шерсти: $furColor, Вес: $weight, Рост: $height Характер: $character ")
        println("----------------------------------------------------------------")
    }

    open fun IsLarge() :Boolean
    {
        if (height >= 40)
            return true
        else return false
    }

    open fun IsSmall() :Boolean
    {
        if (height < 40)
            return true
        else return false
    }


}