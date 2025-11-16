package Introduction.StaticMemeberInsideNonStatic;

public class Singelton {
    //class which allows use of only one object
    //if we want ppl to stop creating object then constructer calling
    // should'nt allowed
    //thoo jugaad karo and make the constructer as private
     private Singelton(){

    }
    private static Singelton instance;
    public static Singelton getInstance(){
        //first check only one object is created or not
        //if cretaed , dont allow
        //else let to create a new object
        if(instance==null){
            instance=new Singelton();
        }
        return instance;
    }

    public static void main(String[] args) {
        Singelton obj1=new Singelton();
        Singelton obj2=new Singelton();
    }

}
