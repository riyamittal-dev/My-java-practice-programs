public class F{
    
    public static void main(String[] args){
       
     String []days ={ "MONDAY" ,"TUESDAY" ,"WEDNESDAY","THURSDAY","FRIDAY"};
       for(int i=1; i<=5; i++)
    {
        System.out.println(  ("   ")+  days[i-1]   );

       for(int j=1;j<=8; j++)
       { System.out.println(" " + (j+8)+"am" + " -" + (j+9)+"am");
       }
    }

    }
}
