import kotlin.random.Random

fun main() {
    println("Игра: Камень-Ножницы-Бумага")
    println("Правила:")
    println("1 - Камень")
    println("2 - Ножницы")
    println("3 - Бумага")
    println()

    while (true) {
        val computerChoice = Random.nextInt(1, 4)
        val playerChoice = getPlayerChoice()

        println("Ваш выбор: ${choiceToString(playerChoice)}")
        println("Компьютер выбрал: ${choiceToString(computerChoice)}")

        if (playerChoice == computerChoice) {
            println("Ничья! Переигрываем.\n")
            continue // Переходим к следующей итерации цикла
        }

        if (isPlayerWin(playerChoice, computerChoice)) {
            println("Вы победили! ")
            break
        } else {
            println("Победил компьютер! ")
            break
        }
    }
}

fun getPlayerChoice(): Int {
    while (true) {
        print("Ваш ход (1, 2 или 3): ")
        val input = readln().trim()

        if (input.isEmpty()) {
            println("Ошибка: вы ничего не ввели. Попробуйте снова.")
            continue
        }

        try {
            val number = input.toInt()
            if (number in 1..3) {
                return number
            } else {
                println("Ошибка: введите 1, 2 или 3.")
            }
        } catch (e: NumberFormatException) {
            println("Ошибка: это не число. Введите 1, 2 или 3.")
        }
    }
}

fun choiceToString(choice: Int): String {
    return when (choice) {
        1 -> "Камень"
        2 -> "Ножницы"
        3 -> "Бумага"
        else -> "Неизвестно"
    }
}

fun isPlayerWin(player: Int, computer: Int): Boolean {
    return (player == 1 && computer == 2) ||
            (player == 2 && computer == 3) ||
            (player == 3 && computer == 1)
}