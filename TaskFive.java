

public class TaskFour{

    public static void main(String[]args){
        

        int n = 7;
        int r = 2;

        int [] result = combinations(n, r);

        System.out.println("n = " + result[0]);
        System.out.println("r = " + result[1]);
        System.out.println("C(" + result[0] + "," + result[1] + ") = " + result[2]);


    }


    public static int []combinations(int n, int r){
    
    int  numerator = 1;
    int denominator = 1;

//    int combination = (numberOne, numberTwo)= (7*6*5*4*3*2*1) / (2*1)(5*4*3*2*1)

        for (int count = 0; count < r; count++){

            numerator *= (n-count);
            denominator *= (count + 1);
        
        


        }
        int combination = numerator / denominator;
         
        int [] arr = {n, r,  combination};

        return arr;


        }
        
        
       

}


