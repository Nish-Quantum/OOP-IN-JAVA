package Introduction.StaticMemeberInsideNonStatic;

public class NonStaticInsideStatic {
    public static void main(String args[]){
        // fun();
        //this gives error as a non sttic class(dependent on object )is called inside
        //a class which is independent of object
        //THUS 1.AN OBJECT MUST BE CREATED OF THSI CLASS MAIN
        //OR FUN METHOD MUST BE MADE INDEPENDENT OF OBJECT(STATIC)
        //->CREATING OBJECT OF CLASS MAIN
        fun();

    }
    static void fun(){
        //->CREATING OBJECT OF CLASS NAME
        NonStaticInsideStatic obj=new NonStaticInsideStatic();

        obj.greeting();
        //you cannot access non static stuff without referencing their instanace
        //in a static context
    }
    void greeting(){
        System.out.println("Hellooo");
    }
    //this cannot be used inside a static class
}
