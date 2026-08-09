public class switchdemo {
// SWITCH STATEMENT (:break; , -> , : yield)
    public static void main(String[] args) {
        
        String day = "Saturday";
        String result = "";

        result = switch(day)
        {

            case "Sunday" : yield "6am";
            case "Monday" : yield "8am";
            default : yield"7am";

          };
          System.out.println(result);
    }
    
}
