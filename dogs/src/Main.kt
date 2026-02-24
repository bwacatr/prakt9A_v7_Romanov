fun main() {
    try {
        var smallDogArray = Array(3) {i -> Small()}
        var largeDogArray = Array(3) {i -> Large()}
        var dogArray = Array(3) { i -> Dog("", "", 0, "", 0, "", 0) }

        var countLarge = 0
        var countSmall = 0

        for (i in 0..2) {
            println("Введите имя собаки")
            dogArray[i].name = readln()

            println("Введите название породы")
            dogArray[i].breedName = readln()

            println("Введите возраст")
            do {
                dogArray[i].age = readln().toInt()
            } while (dogArray[i].age < 0)

            println("Введите цвет шерсти")
            dogArray[i].furColor = readln()

            println("Введите вес")
            do {
                dogArray[i].weight = readln().toInt()
            } while (dogArray[i].weight < 1)

            println("Введите характер пса")
            dogArray[i].character = readln()

            println("Введите рост пса")
            do {
                dogArray[i].height = readln().toInt()
            } while (dogArray[i].height < 1)
        }

        for (i in 0..2)
        {
            if (dogArray[i].IsLarge())
            {
                largeDogArray[countLarge].name = dogArray[i].name
                largeDogArray[countLarge].breedName = dogArray[i].breedName
                largeDogArray[countLarge].age = dogArray[i].age
                largeDogArray[countLarge].furColor = dogArray[i].furColor
                largeDogArray[countLarge].height = dogArray[i].height
                largeDogArray[countLarge].character = dogArray[i].character
                largeDogArray[countLarge].weight = dogArray[i].weight

                countLarge++
            }
            else if (dogArray[i].IsSmall())
            {
                smallDogArray[countSmall].name = dogArray[i].name
                smallDogArray[countSmall].breedName = dogArray[i].breedName
                smallDogArray[countSmall].age = dogArray[i].age
                smallDogArray[countSmall].furColor = dogArray[i].furColor
                smallDogArray[countSmall].height = dogArray[i].height
                smallDogArray[countSmall].character = dogArray[i].character
                smallDogArray[countSmall].weight = dogArray[i].weight

                countSmall++
            }
        }

        var smallDogList : List<Small> = smallDogArray.filterNotNull()
        var largeDogList : List<Large> = largeDogArray.filterNotNull()

        for (i in 0..smallDogList.size - 1)
        {
            if (smallDogList[i].name != "")
                smallDogList[i].InfoSmall(smallDogList[i])
        }

        for (i in 0..largeDogList.size - 1)
        {
            if (largeDogList[i].name != "")
                largeDogList[i].InfoLarge(largeDogList[i])
        }

    }
    catch (e: NumberFormatException)
    {
        println("Неверный тип данных")
    }
}
