
package com.mycompany.lesson55applnthread;

import Thread.MyConsumer;
import Thread.MyProducer;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        MyProducer p1 = new MyProducer();
        MyProducer p2 = new MyProducer();
        //1.16//
        
        MyConsumer m1 = new MyConsumer("Emin");
        MyConsumer m2 = new MyConsumer("Mehdi");
        MyConsumer m3 = new MyConsumer("Vusale");
        MyConsumer m4 = new MyConsumer("Eli");
        MyConsumer m5 = new MyConsumer("Lenny" );
        
        p1.start();
        p2.start();
        
        m1.start();
        m2.start();
        m3.start();
        m4.start();
        m5.start();

        
        
    }
}
