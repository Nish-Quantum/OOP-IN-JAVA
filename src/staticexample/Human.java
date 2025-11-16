package staticexample;

public class Human {
    int age;
    String name;
    int salary;
    boolean married;
    static long population;//long values are by default set to 0
    public Human(int age,String name,int salary,boolean married){
        this.age=age;
        this.name=name;
        this.salary=salary;
        this.married=married;
        Human.population+=1;//can be accessed using class name even this.population works but gives warning
        //warning cause with object it checks if it has population variable
        //else the one initialised inside a class
        //when satic variables are modified accessed or manipulated use it using calss name not object name
        //cause static is accessed without even creating an object,thus they are independent of object
    }

}
