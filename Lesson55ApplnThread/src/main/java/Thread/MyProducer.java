
package Thread;

import java.util.UUID;
public class MyProducer extends Thread {
  
    
    @Override
    public void run(){
    while(true){
Base.List.add(UUID.randomUUID().toString());   
}}
}
