package tricky;
//Find the Leaders in an Array
//Write a Java program to find all leader elements in an array.
//An element is called a leader if it is greater than all the elements to its right. The last element is always a leader.
//Input: 16, 17, 4, 3, 5, 2
//Output: 17, 5, 2
public class LeadersInAnArray {
    public static void main(String[] args) {
        int []arr={16,17,4,3,5,2}; // Leader means greater than all the elements to its right, create array.
for (int i =0;i< arr.length;i++){ // Loop select element one by one
    boolean isLeader = true; //Assume current element is a leader
    for (int j=i+1;j<arr.length;j++){ // this loop check all elements right side of current element
        if (arr[i]<=arr[j]){ // condition check current element smaller than or equal to any element on its right side
           // eg . 16<17 (true)
            isLeader = false; // we change the value to false bcz we found bigger or equal on the right.
            break;// stop checking
        }
    }
    if (isLeader){ // verify whether the current element is still a leader.
        System.out.println(arr[i]+ " "); // if leader is true print element
    }
}

    }
}
