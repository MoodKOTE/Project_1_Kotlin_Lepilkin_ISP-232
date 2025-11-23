import Class.Mage
import Class.Warrior
import Class.Archer
import Class.Hero

fun main() {
    println("Как вас зовут?")
    val nameplayer = readln()

    println("Какой у вас был персонаж?")
    println("1 - Warrior")
    println("2 - Archer")
    println("3 - Mage")
    var choose = readln().lowercase()

    var player: Hero? = null
    var correctInput = false
    while (!correctInput){
        when(choose){
            "warrior", "1" -> {
                player = Warrior(nameplayer)
                player.PrintInfo()
                correctInput = true
            }
            "archer", "2" -> {
                player = Archer(nameplayer)
                player.PrintInfo()
                correctInput = true
            }
            "mage", "3" -> {
                player = Mage(nameplayer)
                player.PrintInfo()
                correctInput = true
            }
            else -> {
                println("Неверный ввод! Попробуйте еще раз:")
                choose = readln().lowercase()}
        }
    }

    println("\n=== ПРОЛОГ ===")
    println("Вы оказываетесь в древнем храме, полном загадок и опасностей.")
    println("Перед вами три загадочные двери...")

    // Первая дверь
    println("\n--- ПЕРВАЯ ДВЕРЬ ---")
    println("Дверь с тремя символами:")
    println("1 - 🔥 Пылающий дракон")
    println("2 - ❄️ Ледяная кристалла")
    println("3 - 🌊 Бегущая вода")
    val chooseDoor1 = readln()

    when(chooseDoor1){
        "1" -> {
            println("За дверью вас ждала ловушка с огненными стрелами!")
            player!!.TakeDamage(10)
        }
        "2" -> {
            println("Ледяные шипы вылетают из стены и ранят вас!")
            player!!.TakeDamage(10)
        }
        "3" -> {
            println("Вы выбрали правильную дверь! За ней вы находите лечебное зелье!")
        }
    }

    // Проверка здоровья после первой двери
    if (player!!.health <= 0) {
        println("Вы умерли :(")
        return
    } else {
        println("У вас осталось ${player.health} hp")
    }

    // Вторая дверь
    println("\n--- ВТОРАЯ ДВЕРЬ ---")
    println("Каждая дверь испускает разный звук:")
    println("1 - 🔔 Тихий звон колокольчиков")
    println("2 - 🌬️ Шум ветра")
    println("3 - 💀 Скрип костей")
    val chooseDoor2 = readln()

    when(chooseDoor2){
        "1" -> {
            println("Колокольчики оказываются звуковой ловушкой!")
            player.TakeDamage(10)
        }
        "2" -> {
            println("Вы выбрали правильную дверь! Ветер приносит запах свободы!")
        }
        "3" -> {
            println("Скелеты-воины атакуют вас!")
            player.TakeDamage(10)
        }
    }

    // Проверка здоровья после второй двери
    if (player.health <= 0) {
        println("Вы умерли :(")
        return
    } else {
        println("У вас осталось ${player.health} hp")
    }

    // Третья дверь
    println("\n--- ТРЕТЬЯ ДВЕРЬ ---")
    println("Двери покрыты древними рунами:")
    println("1 - Руна Мудрости")
    println("2 - Руна Обмана")
    println("3 - Руна Смерти")
    val chooseDoor3 = readln()

    when(chooseDoor3){
        "1" -> {
            println("Вы выбрали правильную дверь! Руны дарят вам мудрость!")
        }
        "2" -> {
            println("Руна обмана активирует иллюзорную ловушку!")
            player.TakeDamage(10)
        }
        "3" -> {
            println("Руна смерти выпускает ядовитые шипы!")
            player.TakeDamage(15)
        }
    }

    // Проверка здоровья после третьей двери
    if (player.health <= 0) {
        println("Вы умерли :(")
        return
    } else {
        println("У вас осталось ${player.health} hp")
    }

    // Финальная загадка босса
    println("\n=== ЛИЧ КОСТЕЙ ===")
    println("Вы успешно прошли все двери и оказываетесь в тронном зале.")
    println("Перед вами восстаёт Лич Костей - древний хранитель храма!")
    println("Его голос звучит как скрип древних камней:")
    println("\"Смертный! Ты дошел далеко, но дальше пройдешь только отгадав мою загадку!\"")
    println("\"У меня есть города, но нет домов; у меня есть горы, но нет деревьев; у меня есть воды, но нет рыб. Что я?\"")

    println("\nВаши варианты ответа:")
    println("1 - Карта")
    println("2 - Сон")
    println("3 - Океан")
    println("4 - Пустыня")

    val answer = readln().lowercase()

    if (answer.contains("карт") || answer == "1") {
        println("\nЛич издает леденящий душу смех: \"ВЕРНО! Карта содержит все это, но не имеет в реальности!\"")
        println("Лич Костей рассыпается в прах, а перед вами открывается выход к сокровищам!")
        println("\n=== ПОБЕДА ===")
        println("Вы находите древние сокровища храма!")
        println("${player.name}, ваше приключение завершилось триумфом!")
        println("Вы покидаете храм с богатствами и славой, о которых будут слагать легенды!")
    } else {
        println("\nЛич в ярости кричит: \"НЕВЕРНО! Правильный ответ - КАРТА!\"")
        println("Лич Костей произносит древнее заклинание и обращает вас в пыль...")
        player.TakeDamage(100)
        println("\n=== КОНЕЦ ИГРЫ ===")
        println("Ваше приключение завершилось здесь...")
    }
}