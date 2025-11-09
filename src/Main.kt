//// Шаг 1
//fun main() {
//    println("Hello, world!")
//}
//
//// Шаг 4
//fun main() {
//    val city = "Москва"
//    var temperature = 20
//    temperature += 5
//
//    val name = "Danara"
//    val birthYear = 2008
//    var age = 17
//    age += 10
//    println("Имя: $name, Год рождения: $birthYear, Возраст: $age")
//}
//
//// Шаг 5
//fun main() {
//    val count: Int = 2
//    println(count)
//
//    // Задание из шага 5
//    val intValue: Int = 10
//    val longValue: Long = 100L
//    val doubleValue: Double = 3.14
//    val floatValue: Float = 2.5f
//    val booleanValue: Boolean = true
//    val charValue: Char = 'A'
//    val stringValue: String = "Hello"
//    val anyValue: Any = "Any type"
//
//    println("Int: $intValue")
//    println("Long: $longValue")
//    println("Double: $doubleValue")
//    println("Float: $floatValue")
//    println("Boolean: $booleanValue")
//    println("Char: $charValue")
//    println("String: $stringValue")
//    println("Any: $anyValue")
//}
//
//// Шаг 6
//fun main() {
//    val game = "Dota 2"
//    val year = 2005
//    val message = "$game - пользовательская карта для Warcraft III, разрабатываемая с $year года"
//    println(message)
//}
//
//// Шаг 7
///*
//    многострочный комментарий
//    функция main -
//    точка входа в программу
//*/
//fun main() { // начало функции main
//    println("Hello, world!") //вывод строки в консоль
//} //конец функции main
//*/

//    val name = "Denis" // Объявить переменную с именем 'name' и присвоить ей значение "Denis"
//    val age = 18 // Объявить переменную возраста
//    println("Hello") // Вывод приветствия
//    println("My name is $name") // Вывод имени
//    println("My age is $age") // Вывод возраста
//    val a = 10 // Объявление переменной a
//    val b = 15 // Объявление переменной b
//    val c = a + b + 8 // Сложение переменных
//    val str = c.toString() // Преобразование числа в строку
//    println(str) // Вывод результата
//    val numList = arrayOf(1, 2, 3) // Создание массива чисел
//    var x = 0 // Инициализация счетчика
//    while (x < 3) { // Цикл while
//        println("Item $x is ${numList[x]}") // Вывод элемента массива
//        x = x + 1 // Увеличение счетчика
//    }
//}

//// Шаг 9
//fun main() {
//    val number: Double = 12.7
//    val integerNumber: Int = number.toInt()
//    println(integerNumber)
//
//    // Задание из шага 9
//    val a: Int = 7
//    val b: Double = 3.5
//    val sum = a + b.toInt()
//    val division = a / b
//    println("Сумма: $sum")
//    println("Деление: $division")
//}
//
//// Шаг 10
//fun main() {
//    var x: Int = 65
//    var isPunk = true
//    var message = "Hello"
//    isPunk = false
//    var y = 15
//    y = y + 10
//}
//
//// Шаг 11
//fun main() {
//    print("Введите имя пользователя: ")
//    val name = readln()
//    println("Ваше имя - $name")
//    print("Введите ваше имя: ")
//    val userName = readln()
//    print("Введите ваш возраст: ")
//    val userAge = readln().toInt()
//    print("Введите ваш пол: ")
//    val userGender = readln()
//    println("Ваше имя: $userName. Ваш возраст: $userAge. Ваш пол: $userGender")
//
//    print("Введите ваше имя: ")
//    val inputName = readln()
//    print("Введите ваш возраст: ")
//    val inputAge = readln().toInt()
//    val futureAge = inputAge + 5
//    println("Через 5 лет вам будет $futureAge лет.")
//}
//
//// Шаг 12
//fun main() {
//    val unreadCount = 5
//    val readCount = 100
//    println("У вас ${unreadCount + readCount} сообщений.")
//    val a = 10
//    val b = 3
//    println("Сумма: ${a + b}")
//    println("Разность: ${a - b}")
//    println("Произведение: ${a * b}")
//    println("Частное: ${a / b}")
//    println("Остаток: ${a % b}")
//
//    print("Введите первое число: ")
//    val num1 = readln().toInt()
//    print("Введите второе число: ")
//    val num2 = readln().toInt()
//
//    println("Сумма: ${num1 + num2}")
//    println("Разность: ${num1 - num2}")
//    println("Произведение: ${num1 * num2}")
//    println("Частное: ${num1 / num2}")
//    println("Остаток: ${num1 % num2}")
//}
//
//// Шаг 13
//fun main() {
//    var count: Int = 10
//    println(count)
//
//    count = count + 1
//    println(count)
//
//    count++
//    println(count)
//
//    count--
//    println(count)
//}
//
//// Шаг 14
//fun main() {
//    val a = 5
//    val b = 2
//    println(a / b)
//    println(a % b)
//
//    print("Введите общее количество секунд: ")
//    val totalSeconds = readln().toInt()
//
//    val hours = totalSeconds / 3600
//    val minutes = totalSeconds % 3600 / 60
//    val seconds = totalSeconds % 3600 % 60
//
//    println("$hours ч $minutes мин $seconds сек")
//}
//
//// Шаг 15
//fun main() {
//    print("Введите температуру в Фаренгейтах: ")
//    val fahrenheit = readln().toDouble()
//    val celsius = (fahrenheit - 32) * 5 / 9
//    println("${fahrenheit}F = ${celsius}C")
//}