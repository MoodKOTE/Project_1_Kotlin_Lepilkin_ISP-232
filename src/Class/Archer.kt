package Class

class Archer (name: String): Hero(name = name,"Archer", health = 75, damage = 25){
    override fun PrintInfo(){
        println("Name: $name | Class: $class1 | Health: $health | Damage: $damage")
    }
    override fun TakeDamage(hit: Int) {
        health -= hit
    }
}