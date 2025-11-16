package Introduction.StaticMemeberInsideNonStatic;

public class InnerClass {
    //outside class cannot be static
    static class Test{
        String name;//if this was static both A.name and B.name would print Rhaul Rahul
        public Test(String name){
            this.name=name;
        }
    }
    //this static class is created inside class innerclass thus though
    //it is static varies and has name different for Test object A and B
    public static void main(String args[]){
       Test A=new Test("Kunal");
        Test B=new Test("Rahul");
        System.out.println(A.name);
        System.out.println(B.name);
    }


}
//static class A{...}
//this one will give error

