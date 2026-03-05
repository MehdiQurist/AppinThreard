
package Thread;

public class MyConsumer extends Thread {

    private String name;
    
    public MyConsumer(String name){
    this.name = name;
    }
    
    
  @Override
  public void run(){
  while(true){
  int LastIndex = Base.List.size()-1;
  if(LastIndex > -1){
  String str = Base.List.remove(LastIndex);
  
      System.out.println(name+"is Process");
  }  }}
    
    
    
}
