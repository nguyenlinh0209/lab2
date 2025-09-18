package com.example.lab2

fun main() {
    val tv = SmartTvDevice("Android TV", "Entertainment")
    val light = SmartLightDevice("Google Light", "Utility")

    val smartHome = SmartHome(tv, light)

    smartHome.turnOnTv()
    smartHome.turnOnLight()

    println("Devices turned on: ${smartHome.deviceTurnOnCount}")

    smartHome.increaseTvVolume()
    smartHome.nextTvChannel()
    smartHome.previousTvChannel()
    smartHome.decreaseTvVolume()

    smartHome.increaseLightBrightness()
    smartHome.decreaseLightBrightness()

    smartHome.turnOffTv()
    smartHome.turnOffLight()

    println("Devices still on: ${smartHome.deviceTurnOnCount}")
}
