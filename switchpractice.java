public class switchpractice {
public static void main(String[] args) {
    
    String day= "monday";
    
    switch(day)
    {
    case "sunday"-> day= "6am";
     case "tuesday"->  day="7am";
     case "monday"->  day="8am";
     default ->  day="5am";
    }
    System.out.println(day);

}
 
}
