class Location (
    val name: String = "Неизвестное",
    val dangerLevel: String = "Низкий",
    var requiredLevel: Int = 1
){
    fun isDangerous(): Boolean{
        return dangerLevel == "Высокий"
    }
    fun printInfo(){
        println("Локация: $name \nСложность: $dangerLevel \nУровень: $requiredLevel")
    }
}