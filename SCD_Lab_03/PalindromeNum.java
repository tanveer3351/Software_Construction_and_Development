import java.util.Scanner;
class PalindromeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number : ");
       
        String input = sc.nextLine();
		
        int size = input.length();
        int end = size-1;


        if (input.matches("^[0-9]+$")) {
            int i;
            for(i=0; i<size/2; i++){
                if(input.charAt(i)!=input.charAt(end)){
                    System.out.println("Number is not Palindrome");
                    System.exit(0);
                }
                end--;
            }
            System.out.println("Number is Palindrome");
            
        } else {
            System.out.println("Invalid Input");
        }
        
    }
}