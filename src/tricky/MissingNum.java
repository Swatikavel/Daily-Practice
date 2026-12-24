package tricky;
//Find the missing number in an array.

public class MissingNum {
    public static void main(String[] args) {
        int []arr={1,2,4,5}; // declare arr contains 1 missing num
        int n = 5; // expected num 1to5 --5
        int total = n*(n+1)/2; //5*(5+1)/2  =15  calculate expected sum
        int sum = 0; // store sum of array element
        for (int i =0; i< arr.length;i++){ // loop add all elements
            sum = sum + arr[i]; // adds each element = 12
        }
        int missing = total - sum; //actual element count 15 -12  total - sum
        System.out.println("Missing Number:" + missing); // missing num 3
    }
}
