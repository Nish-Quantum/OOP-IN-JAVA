package Packages;

public class Package {
    String name;
    public static void main(String args[]){
        A name=new A("kunal");
        System.out.println(A.name);
    }
    public static  class A{
        static String name;
        public A(String name){
            this.name=name;
        }
    }
}
