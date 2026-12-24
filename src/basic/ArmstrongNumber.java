package basic;
//Check whether a number is an Armstrong number.
public class ArmstrongNumber {
    public static void main(String[] args) {
int num = 153; // declare num 153
int original = num; // store original num  153 bcz we will change num inside while loop
int sum = 0;//store sum of each digit
while (num>0){ //loop execute  as long as number is greater than zero
    int digit = num %10;  // variable represent modules gives reminder 153%10 we get last digit 3.
    sum= sum+(digit * digit*digit); //0+ 3*3*3 =27.
    num = num/10;  //153/10 =15
}
if (sum ==original){ // sum 153 and original 153 both are equal
    System.out.println("Armstrong Number");
}else {
    System.out.println("Not an Armstrong number");
}

    }
}
