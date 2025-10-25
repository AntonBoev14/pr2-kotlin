fun main() {
    while (true) {
        println("1. Подсчет различных цифр в двумерном массиве")
        println("2. Проверка симметричности матрицы")
        println("3. Шифрование и дешифрование текста")
        println("4. Пересечение массивов с учетом повторений")
        println("5. Группировка слов по одинаковым буквам")
        println("0. Выход из приложения")
        println("Введите пункт меню:")

        val punkt = readln()

        when (punkt) {
            "0" -> {
                println("Выход из приложения")
                return
            }
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "4" -> task4()
            "5" -> task5()
            else -> println("Неверный пункт меню")
        }
    }
}

// Задача 1: Подсчет различных цифр в двумерном массиве
fun task1() {
    println("Введите количество строк: ")
    val rows = readln().toIntOrNull()
    println("Введите количество столбцов: ")
    val cols = readln().toIntOrNull()

    if (rows == null || cols == null || rows <= 0 || cols <= 0) {
        println("Ошибка: введите корректные размеры массива")
        return
    }

    val matrix = Array(rows) { IntArray(cols) }
    println("Введите $rows строк по $cols трехзначных чисел:")

    for (i in 0 until rows) {
        for (j in 0 until cols) {
            val number = readln().toIntOrNull()
            if (number == null || number < 100 || number > 999) {
                println("Ошибка: введите трехзначное число")
                return
            }
            matrix[i][j] = number
        }
    }

    // Вывод массива
    println("\nВведенный массив:")
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            print("${matrix[i][j]}\t")
        }
        println()
    }

    // Подсчет различных цифр
    val digits = mutableSetOf<Char>()
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            val numberStr = matrix[i][j].toString()
            for (digit in numberStr) {
                digits.add(digit)
            }
        }
    }

    println("В массиве использовано ${digits.size} различных цифр")
}

// Задача 2: Проверка симметричности матрицы
fun task2() {
    val size = 5
    val matrix = Array(size) { IntArray(size) }

    println("Введите матрицу 5x5 (25 чисел):")

    for (i in 0 until size) {
        for (j in 0 until size) {
            val number = readln().toIntOrNull()
            if (number == null) {
                println("Ошибка: введите корректное число")
                return
            }
            matrix[i][j] = number
        }
    }

    // Вывод матрицы
    println("\nВведенная матрица:")
    for (i in 0 until size) {
        for (j in 0 until size) {
            print("${matrix[i][j]}\t")
        }
        println()
    }

    // Проверка симметричности
    var isSymmetric = true
    for (i in 0 until size) {
        for (j in i + 1 until size) {
            if (matrix[i][j] != matrix[j][i]) {
                isSymmetric = false
                break
            }
        }
        if (!isSymmetric) break
    }

    if (isSymmetric) {
        println("Матрица симметрична относительно главной диагонали")
    } else {
        println("Матрица НЕ симметрична относительно главной диагонали")
    }
}

// Задача 3: Шифрование и дешифрование текста
fun task3() {
    val alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"

    println("Введите перестановку алфавита (33 числа через пробел): ")
    val input = readln()
    val permutation = input.split(" ").map { it.toIntOrNull() }

    if (permutation.size != 33 || permutation.any { it == null || it !in 1..33 }) {
        println("Ошибка: введите 33 числа от 1 до 33")
        return
    }

    // Создаем зашифрованный алфавит
    val encryptedAlphabet = CharArray(33)
    for (i in 0 until 33) {
        encryptedAlphabet[permutation[i]!! - 1] = alphabet[i]
    }

    println("Выберите операцию:")
    println("1 - Зашифровать")
    println("2 - Расшифровать")
    val operation = readln()

    println("Введите ключевое слово: ")
    val key = readln().uppercase().replace("Ё", "Е")

    println("Введите текст: ")
    val text = readln().uppercase().replace("Ё", "Е")

    when (operation) {
        "1" -> {
            val encrypted = encryptText(text, key, alphabet, String(encryptedAlphabet))
            println("Зашифрованный текст: $encrypted")
        }
        "2" -> {
            val decrypted = decryptText(text, key, alphabet, String(encryptedAlphabet))
            println("Расшифрованный текст: $decrypted")
        }
        else -> println("Неверный выбор операции")
    }
}

fun encryptText(text: String, key: String, alphabet: String, encryptedAlphabet: String): String {
    val result = StringBuilder()
    var keyIndex = 0

    for (char in text) {
        if (char == ' ') {
            result.append(' ')
            continue
        }

        val pos = alphabet.indexOf(char)
        if (pos == -1) {
            result.append(char)
            continue
        }

        val shift = alphabet.indexOf(key[keyIndex % key.length])
        val newPos = (pos + shift) % 33
        result.append(encryptedAlphabet[newPos])

        keyIndex++
    }

    return result.toString()
}

fun decryptText(text: String, key: String, alphabet: String, encryptedAlphabet: String): String {
    val result = StringBuilder()
    var keyIndex = 0

    for (char in text) {
        if (char == ' ') {
            result.append(' ')
            continue
        }

        val pos = encryptedAlphabet.indexOf(char)
        if (pos == -1) {
            result.append(char)
            continue
        }

        val shift = alphabet.indexOf(key[keyIndex % key.length])
        val newPos = (pos - shift + 33) % 33
        result.append(alphabet[newPos])

        keyIndex++
    }

    return result.toString()
}

// Задача 4: Пересечение массивов с учетом повторений
fun task4() {
    println("Введите первый массив (числа через пробел): ")
    val input1 = readln()
    val arr1 = input1.split(" ").map { it.toIntOrNull() }

    if (arr1.any { it == null }) {
        println("Ошибка: введите корректные числа для первого массива")
        return
    }

    println("Введите второй массив (числа через пробел): ")
    val input2 = readln()
    val arr2 = input2.split(" ").map { it.toIntOrNull() }

    if (arr2.any { it == null }) {
        println("Ошибка: введите корректные числа для второго массива")
        return
    }

    val intArr1 = arr1.map { it!! }
    val intArr2 = arr2.map { it!! }

    val frequency1 = mutableMapOf<Int, Int>()
    val frequency2 = mutableMapOf<Int, Int>()

    // Подсчет частот в первом массиве
    for (num in intArr1) {
        frequency1[num] = frequency1.getOrDefault(num, 0) + 1
    }

    // Подсчет частот во втором массиве
    for (num in intArr2) {
        frequency2[num] = frequency2.getOrDefault(num, 0) + 1
    }

    // Находим пересечение с учетом минимальных частот
    val result = mutableListOf<Int>()
    for ((num, count1) in frequency1) {
        if (num in frequency2) {
            val count2 = frequency2[num]!!
            val minCount = minOf(count1, count2)
            repeat(minCount) {
                result.add(num)
            }
        }
    }

    result.sort()
    println("Пересечение массивов: [${result.joinToString()}]")
}

// Задача 5: Группировка слов по одинаковым буквам
fun task5() {
    println("Введите слова через пробел: ")
    val input = readln()
    val words = input.split(" ").map { it.lowercase() }

    val groups = mutableMapOf<String, MutableList<String>>()

    for (word in words) {
        val sortedWord = word.toCharArray().sorted().joinToString("")
        if (sortedWord !in groups) {
            groups[sortedWord] = mutableListOf()
        }
        groups[sortedWord]!!.add(word)
    }

    println("\nГруппы слов:")
    for ((_, group) in groups) {
        println("\"${group.joinToString("\", \"")}\"")
    }
}