package string;

import java.util.Collections;

//Write a Java program to find the first non-repeated character in a given String.
public class NonRepeatedChar {
    public static void main(String[] args) {
        String s = "swiss";  // create the string object
        for (int i =0; i<s.length();i++){ // provide loop iterate characters
            boolean repeated = false;  // initialize the variable default value.
            for (int j =0;j<s.length();j++){ // provide second loop to iterate compare to first loop and check the repeated chars
        if (i!=j && s.charAt(i) == s.charAt(j)){ // condition check both loops using index
            repeated = true; // if repeated chars available return true
            break;  // and terminate loop.
        }
    }
            if (!repeated) {  // if char not repeated in string
                System.out.println("First non-repeated character: "
                        + s.charAt(i));  // print the char using charIndex.
                break;  // terminate.
            }
}
    }
}
// we create a string object as swiss.
// using 2 loops check the character which is repeated
// provide the condition to check repeated char
// and using charAt Index get output.