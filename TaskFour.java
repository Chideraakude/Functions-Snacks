
public class TaskFour{

    public static void main(String[]args){
    System.out.println(evenIndexes("Beijing Chicago"));


    }


    public static String evenIndexes(String name){
    
    name = "Beijing Chicago";

    String result = "";

//    name = name.toLowerCase();

        for(int count = 1; count < name.length(); count+=2){
            result += name.charAt(count);        


        }

        return result;
    }   



}
