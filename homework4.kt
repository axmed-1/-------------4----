    //1задание
    fun main(){
    showGameLogo("Кс2")
    showGameLogo("Танки")

    //2задание
    showEnemy("Шрек",2)
    showEnemy("осел",5)

    //3задание
   spawnEnemy("Помидор")
    spawnEnemy("огурец", isBoss = true)
    
    // Задание 4
    spawnEnemy("Франко", 300)
    spawnEnemy("Король Тьмы", 500, true)
    
    // Задание 5
 
    createQuest("Найти кота")
    createQuest("Спасти принцессу", 100, true)
    
    // Задание 6
   
    val xpForLevel5 = calculateXP(10)
    println("Для 5 уровня нужно: $xpForLevel5 опыта")
    
    // Задание 7
    val hasSword = checkInventory("Меч")
    val hasPotion = checkInventory("Зелье")
    println("Меч в инвентаре: $hasSword")
    println("Зелье в инвентаре: $hasPotion")
    
    // Задание 8
    castSpell()
    castSpell("Огненный шар")
    castSpell("Ледяная стрела", 75)
    
    // Задание 9
    println(createWeapon("Меч света"))
    println(createWeapon("Топор", 25))
    println(createWeapon(30, true))
    
    // Задание 10
    heal()
    heal(25)
    heal(50, true)
}

// Задание 1
fun showGameLogo() {
    
}

// Задание 2
fun showEnemy(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}

// Задание 3
fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    val bossText = if (isBoss) " | БОСС!" else ""
    println("Враг: $name (Здоровье: $health HP$bossText)")
}

// Задание 5
fun createQuest(title: String, reward: Int = 50, isMain: Boolean = false) {
    val mainText = if (isMain) " | ОСНОВНОЙ" else ""
    println("Квест: $title (Награда: $reward золота$mainText)")
}

// Задание 6
fun calculateXP(level: Int): Int {
    return level * 1000
}

// Задание 7
fun checkInventory(item: String): Boolean {
    return item == "Меч"
}

// Задание 8
fun castSpell() {
    println("Каст случайного заклинания!")
}

fun castSpell(spell: String) {
    println("Каст заклинания $spell!")
}

fun castSpell(spell: String, power: Int) {
    println("Каст $spell с силой $power!")
}

// Задание 9
fun createWeapon(name: String): String {
    return "Оружие: $name"
}

fun createWeapon(name: String, damage: Int): String {
    return "Оружие: $name (Урон: $damage)"
}

fun createWeapon(damage: Int, isMagic: Boolean): String {
    val type = if (isMagic) "Магическое" else "Обычное"
    return "$type оружие (Урон: $damage)"
}

// Задание 10
fun heal() {
    println("Лечение: +10 HP")
}

fun heal(amount: Int) {
    println("Лечение: +$amount HP")
}

fun heal(amount: Int, isPotion: Boolean) {
    if (isPotion) {
        println("Выпито зелье (+$amount HP)")
    } else {
        println("Заклинание лечения (+$amount HP)")
    }
}

