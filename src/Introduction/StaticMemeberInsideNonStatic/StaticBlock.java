package Introduction.StaticMemeberInsideNonStatic;

public class StaticBlock {
    static int a=4;
    static int b;
    static{
        System.out.println("i am in static block");
        b=a*5;
        //will only run once when the class is loaded for the first time
    }

    public static void main(String[] args) {
        StaticBlock obj=new StaticBlock();
        System.out.println(StaticBlock.a+" "+StaticBlock.b);
        StaticBlock.b+=3;
        StaticBlock obj2=new StaticBlock();
        //here new object got created
        //but still static block got executed only once when the first object got
        //created (when the calss is loaded for the first time)else it
        //should have been displayed the same static message 2 times
        //when obj2 was created
        //also its not a=20 again
        System.out.println(StaticBlock.a+" "+StaticBlock.b);
    }
}
