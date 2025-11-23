package Class

class Mage (name: String): Hero(name = name,"Mage", health = 50, damage = 50){
    override fun PrintInfo(){
        println("Name: $name | Class: $class1 | Health: $health | Damage: $damage")
    }
    override fun TakeDamage(hit: Int) {
        health -= hit
    }
}