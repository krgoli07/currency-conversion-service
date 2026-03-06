import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;

public class find2ndLargestNum {

    public static void main(String args[]){

        int [] nums = {10, 80, 30, 20, 60};

        Optional<Integer> secondLargest =  Arrays.stream(nums)
                                        .boxed()
                                        .distinct()                                        
                                        .sorted(Comparator.reverseOrder())
                                        .skip(1)
                                        .findFirst();
//                                        .map(Integer);

        System.out.println("Second Largest Number: " + secondLargest);

        // OptionalInt secondMax = Arrays.stream(nums)
        // .distinct()                           // 1. Keep only unique elements
        // .boxed()                              // 2. Convert to Stream<Integer> for reverse sort
        // .sorted(Comparator.reverseOrder())    // 3. Sort in descending order
        // .skip(1)                              // 4. Skip the first (largest) element
        // .findFirst()                          // 5. Get the next element (second largest)
        // .map(Integer::intValue);

// Single pass - most efficient

        // if (nums.length < 2){
        //     System.out.println("Array does not have enough elements");
        //     return;
        // }

        // int largest = Integer.MIN_VALUE;
        // int secondLargest = Integer.MIN_VALUE;

        // for (int num : nums){
        //     if (num > largest){
        //         secondLargest = largest;
        //         largest = num;
        //     }else if (num > secondLargest && num < largest){
        //         secondLargest = num;
        //     }
        // }

        //System.out.println("Second Larget Number : " + secondLargest);

//Sort and find
        // if (nums.length < 2){
        //     System.out.println("Array does not have enough elements");
        // }else {

        //     Arrays.sort(nums);

        //     int secondLargest = nums[nums.length - 2];
        //     System.out.println("Second larget number is : " + secondLargest);

        // }

    }
}