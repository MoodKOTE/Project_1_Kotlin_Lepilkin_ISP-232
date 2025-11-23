package Class

class Warrior (name: String): Hero(name = name,"Warrior", health = 100, damage = 10){
    override fun PrintInfo(){
        println("Name: $name | Class: $class1 | Health: $health | Damage: $damage")
    }

    override fun TakeDamage(hit: Int) {
        health -= hit
    }
}
