package staticexample;
//no need to import human class since these 2 are in thesame package
public class Main {
    public static void main(String[] args) {
        Human A=new Human(32,"kunal",34000,true);
        Human B=new Human(33,"rahul",234444,false);
        System.out.println(A.population);
        System.out.println(B.population);
        //these two print 1,1 but we need sum and population each time adds up
    }
    
}
