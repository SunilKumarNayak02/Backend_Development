package Chapter02.sesson01;

/* Multiline Comment
Develop a program to show the usage of
all three types comments in adding two numbers.*/
//single line comments
/** documentation comment
 * This Class is used for adding given two values.
 * @Author Sunil Kumar Nayak
 * @Since 1.0
 * */
public class Progm_01_Addition {
        //add
                    //parameter
    static int add(int x, int y){
         return x+y;
    }
       //sub
    void m1(){
        int a = 10;
        int b = 20;
        int c = a-b;
        System.out.println("Subtraction of Two Number: "+c);
    }
       //mul
    void m2(int d, int e){    //Method Defination
        int f = d*e;
        System.out.println("Multiplication of Two Number: "+f);
    }
    public static void main(String[] args) {
                                          //Arguments
        int add = Progm_01_Addition.add(10, 20);
        System.out.println("Addition of Two Number: "+add);

        //creating Objects
        Progm_01_Addition prog=new Progm_01_Addition();
        prog.m1();
        prog.m2(10,20); //calling m2() by passing two arguments 10 and 20
    }
}
