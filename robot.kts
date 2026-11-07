#!/usr/bin/env kotlin

import java.awt.Robot
import java.util.Scanner

System.setProperty("java.awt.headless", "false")
start()
fun start(){
    val x=1070
    val y=385
    val v=165
    val d=210L
    val k=true
    val a=true
    //ctrl+f2
    
    val r=Robot()
    if(a){
        while(true){
            repeat(8){
                println(48+it)
                r.keyPress(48+it)
                r.keyRelease(48+it)
            }
            repeat(4){
                println(48+it)
                r.keyPress(55-it)
                r.keyRelease(55-it)
            }
            Thread.sleep(100)
        }
    }
    if(k){
        val w8=Scanner(System.`in`)
        r.mouseMove(x,y)
        w8.nextLine()
        Thread.sleep(3000)
        r.mouseMove(x,y)
        r.click()
        r.mouseMove(x,y+v)
        w8.nextLine()
        Thread.sleep(3000)
        w8.close()
    }
    r.mouseMove(x,y)
    repeat(1000){
        Thread.sleep(d)
        r.click()
        r.mouseMove(x,y+v)
        r.click()
        r.mouseMove(x,y)
    }
}
