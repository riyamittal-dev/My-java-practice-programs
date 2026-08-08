public class ternary {

    public static void main(String[] args)
     {
       // TERNARY OPERATOR (IF THE OUTCOME IS EVEN/TRUE THEN IT WILL PRINT THE FIRST NUMBER AFTER THE ? AND IF THE OUTCOME IS ODD/FALSE THEN IT WILL PRINT THE SECOND NUMBER) 
        int a = 5;
        int b = 2;

        // if(a%2=0)
        //  b = 20;

        // else
        //   b = 10;

        //?:


        b = a%2==0? 20 : 40;

        System.out.println(b);
    }
    
}
