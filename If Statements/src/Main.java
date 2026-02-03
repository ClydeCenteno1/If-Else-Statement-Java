import java.util.Scanner;

public class Main {
    public static void main (String[] args){

        // If Statements

        Scanner scanner =  new Scanner(System.in);

        String name;
        int age = 0;
        boolean isStudent;

        System.out.print("What is your name: ");
        name = scanner.nextLine();

        System.out.print("How old are you: ");
        age = scanner.nextInt();

        System.out.print("Are you a student of RTU? (true/false): ");
        isStudent = scanner.nextBoolean();


        //Name Groups
        if(name.isEmpty()){
            System.out.println("Please write your name.");
        }
        else{
            System.out.println("Hello, "+name);
        }

        //Age Groups
        if(age>=65){
            System.out.println("You are a Senior!");
        }

        else if (age>=18){
            System.out.println("You are an ADULT!");
        }

        else if(age<0){
            System.out.println("You haven't been born yet!");
        }

        else if(age>=13){
            System.out.println("You are a TEENAGER!");
        }

        else {
            System.out.println("You are NOT an adult!");
        }


        //isStudent Group
        if(isStudent){
            System.out.println("You are a student of RTU!");
        }
        else {
            System.out.println("You are NOT a student of RTU!");
        }
        scanner.close();
    }
}
