package Class

open class Hero (val name: String, var class1: String, var health: Int, val damage: Int){
     open fun PrintInfo(){
        println("Name: $name | Class: $class1 | Health: $health | Damage: $damage")
    }
    open fun TakeDamage(hit: Int){
        health -= hit
    }
}

