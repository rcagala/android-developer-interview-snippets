class LightBulb {

    fun turnOn() {
        println("Light bulb is on")
    }

    fun turnOff() {
        println("Light bulb is off")
    }
}

class Switch(private val bulb: LightBulb) {

    fun operate() {
        bulb.turnOn()
        println("Switching light on")
    }
}
