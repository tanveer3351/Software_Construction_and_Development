import java.util.Scanner;
class checkPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number : ");
       
        int num = sc.nextInt();

        if(num>=1 && num<=100){
            boolean isPrime = true;

            if(num<2){
                isPrime = false;
            }else {
                for(int i=2; i<=Math.sqrt(num); i++){
                    if(num%i==0){
                        isPrime = false;
                    }
                }
            }


            if(isPrime){
                System.out.println("The number is Prime!");
            }else{
                System.out.println("The number is not Prime!");
            }

        }else{
            System.out.println("The number is not in range [1-100]");
        }


    }
}