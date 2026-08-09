public class switchpractice2 {

    public static void main(String[] args) {
         
        String day = "sunday";
        day= switch (day)
        {
        case "monday": yield "2am";
        default : yield "notime";
        }; // we use ; this symbol to close the switch expression and ends the assignment statement 
        System.out.println(day);
    }
    
}
