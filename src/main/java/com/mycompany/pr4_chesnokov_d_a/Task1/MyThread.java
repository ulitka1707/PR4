/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_chesnokov_d_a.Task1;

/**
 *
 * @author Student 3
 */
public class MyThread  extends Thread{
 @Override
 public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    } 

 
}
