package string;

public class RepeatedCharsAndCount {
    public static void main(String[] args) {
        String str = "aappleeee";  // create string
        String result =""; // use variable which represent empty string
        int count =1; // count for string and empty string
        for (int i=0; i<str.length()-1;i++){ // loop iterate and check character which is repeated
            if(str.charAt(i)==str.charAt(i+1)){ // condition check string using index and compare to repeated each char
                count++; // get count +1 add if chars repeated in given string.
             }
            else {
                result = result +str.charAt(i)+count; // condition check char index elements and count
                count =1; // count will be add +1.
            }
        }
        result = result+str.charAt(str.length()-1)+count; // String elements count until last index -1.
        System.out.println("Original String:" +str); // print original string
        System.out.println("Compressed String:"+ result); // count with chars repeated element.
    }
}
