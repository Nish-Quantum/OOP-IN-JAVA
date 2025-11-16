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
//static only applies to class members, not to standalone classes.But you CAN declare a static class inside another class:
//This allows:
//------>Using the nested class without needing an object of Outer
//------>Declaring normal (non-static) fields inside it (like name)
