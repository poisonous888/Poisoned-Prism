#!/usr/bin/env kotlin

import java.awt.Robot
import java.lang.System.gc
        
System.setProperty("java.awt.headless", "false")
start()
fun start(){
    val robot=Robot()
    var x=0
    while(x<1000){
        for(e in 0..3)gc()
        robot.mouseMove(530,500)
        robot.click()
        robot.mouseMove(530,670)
        robot.click()
        robot.mouseMove(530,500)
        x++
    }
}
