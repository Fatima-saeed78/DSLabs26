package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Arrayss arr=new Arrayss();
       int []numbers={1,2,3,4,5,74,2,6,36};
      // Arrays.sort(numbers);
//       arr.traverSal(numbers);
//       arr.update(numbers,7,9);
       arr.shift_left_delete(numbers,3);
        arr.shift_left_delete(numbers,3);

        arr.traverSal(numbers);
       // int result=arr.linearSearch(numbers,33);
//        int result=arr.binarySearch(numbers,74,0,numbers.length-1);
//
//        if(result!=-1)
//            System.out.println("value found at index:"+result);
//        else
//            System.out.println("value not found");




        // int []numbers2=new int [10];
//        arr.input(numbers2);
//        arr.traverSal(numbers2);
//        arr.revers_traverSal(numbers2);


       // System.out.println(Arrays.toString(numbers));







    }

}
