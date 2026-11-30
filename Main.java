import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                                  /*
                            Nawaf Al Jehani
                               Exercise 4
                             29 nov 2026
                                  */


        // Q1:

        int numbers[] = {50, -20, 0, 30, 40, 60, 10};

        if (numbers.length >= 2) {
            System.out.println(numbers[0] == numbers[numbers.length - 1]);
        }


        // Q2 :


        int numbers_Q2[] = {1, 4, 17, 7, 25, 3, 100};

        double sum = 0;

        for (int num : numbers_Q2) {
            sum += num;
        }
        System.out.println("The Average is :" + sum / numbers_Q2.length);

// برنت هنا : 
        // Q3 :

        int Number_Q3[] = {20,30,40};
        {

            int first = Number_Q3[0];

            int last = Number_Q3[Number_Q3.length - 1];

                 int larger;


                if (first > last) {
                     larger = first;
                 } else {
                     larger = last;
                }
                System.out.println("Larger value between first and last element: " + larger);

        }


        // Q4

        int[] number_q4 = {20, 30, 40};


        int[] newArray = {number_q4[2], number_q4[1], number_q4[0]};

        System.out.println("New array after swapping the first and last elements: " + Arrays.toString(newArray));

// هنا عدل الاري مختلف.


        //Q5
        int[] numbers_q5 = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        int[] newArrayQ5 = new int[numbers_q5.length];
        int indexQ5 = 0;

        for (int i = 0; i < numbers_q5.length; i++) {
            if (numbers_q5[i] % 2 != 0) {
                newArrayQ5[indexQ5++] = numbers_q5[i];
            }
        }

        for (int i = 0; i < numbers_q5.length; i++) {
            if (numbers_q5[i] % 2 == 0) {
                newArrayQ5[indexQ5++] = numbers_q5[i];
            }
        }

        System.out.println(Arrays.toString(newArrayQ5));

      //Q6
        int[] numbers_Q6A = {2, 3, 6, 6, 4};
        int[] numbers_Q6B  = {2, 3, 6, 6, 4};

        System.out.println(Arrays.equals( numbers_Q6A, numbers_Q6B));




    }
}
