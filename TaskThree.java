


import java.util.Arrays;

public class TaskThree{

    public static void main(String[]args){

        int [] myCounts = vowelsAndConsonants("Chidera");

        System.out.println(Arrays.toString(myCounts));

    }


    public static int [] vowelsAndConsonants(String name){
    
    name = "Chidera";

    int vowels = 0;
    int consonants = 0;

    name = name.toLowerCase();

        for(int count = 0; count < name.length(); count++){
            char character = name.charAt(count);

            if (character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u'){
                vowels++;


            }
            else{
                consonants++;
            }
            


        }
        int[] arr = {vowels, consonants};

        return arr;
    }   



}
