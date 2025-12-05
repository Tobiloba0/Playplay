import java.util.Arrays;
public class EvenOdd{
    public static void main(String[]args){
    int [] numbers = {1,2,5,12,7};
//    System.out.println(Arrays.toString(evenOdd(numbers)));

//      int[] numbers = {48, 36, 10, 19, 12, 17,177};
      int number = 3;
      System.out.println(Arrays.toString(checkingSum(numbers, number)));
    }

      public static int[]evenOdd(int[]numbers){
      int [] newArray = new int[numbers.length];
      int count = 0;
      int negative = -1;
        for(int index = 0; index < numbers.length; index++){
            if (numbers[index] % 2 == 0){
            newArray[index] = numbers[index] * numbers[index];
            
            }else if (numbers[index] % 2 == 1){
            newArray[index] = numbers[index] + 1;

            }else if(numbers[index] < 0){
            newArray[index] = -2;
            }

            }return newArray;
        }
        public static int[] largestAndSmallest(int[]numbers){
        int [] newArray = new int[2];
        int largest = numbers[0];
        int smallest = numbers[0]; 

        for(int index = 0; index < numbers.length; index++){
        if (numbers[index] >= largest){
        largest = numbers[index];
        newArray[0] = index;
        
        }else if(numbers[index] <= smallest){
        smallest = numbers[index]; 
        newArray[1] = index;                
        }

            }
        return newArray;
        }
        public static int difference(int[]numbers){
        int largest = numbers[0];
        int smallest = numbers[0]; 

        for(int index = 0; index < numbers.length; index++){
        if (numbers[index] >= largest){
        largest = numbers[index];
        
        }else if(numbers[index] <= smallest){
        smallest = numbers[index];                 
        }

            }
        return largest - smallest;
        }
 
        public static int[] checkingSum(int[]numbers, int number){
        int [] newArray = new int [2];
        for(int index = 0; index < numbers.length; index++){
            for(int count = 0; count < numbers.length; count++){
             int total = numbers[index]+numbers[count];
             if (total == number){
             newArray[0] = index;
             newArray[1] = count;             
            } 
            }//innerloop
            
            
         }//outerloop

            return newArray;
            
        
        }//method closing     
}
