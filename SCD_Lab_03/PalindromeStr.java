import java.util.Scanner;
class PalindromeStr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the word : ");
       
        String word;
        word = sc.nextLine();
        int size = word.length();
        int end = size-1;


        if (word.matches("^[a-zA-Z]+$")) {
            word = word.toLowerCase();
            int i;
            for(i=0; i<size/2; i++){
                if(word.charAt(i)!=word.charAt(end)){
                    System.out.println("Word is not Palindrome");
                    System.exit(0);
                }
                end--;
            }
            System.out.println("Word is Palindrome");
            
        } else {
            System.out.println("Invalid Input");
        }
        
    }
}