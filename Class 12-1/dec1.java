import java.util.Scanner;
public class dec1 {
    public static void main(String[] args) {
        String[] names = {"Grace", "Camryn", "Josie"}; 

        int num = names.length; 
        int i = 0; 

        // while loop (oops)
        System.out.println("While:");
        while (i < num) {
            System.out.println(names[i]);
            i ++; 
        } 

        // for loop
        System.out.println("For:");
        for (i=0; i < num; i++){
            System.out.println(names[i]);
        }

        // shorthand version
        System.out.println("Shorthand:");
        for (String k : names) {
            System.out.println(k);
        }


        // switch/case days of the week 
        Scanner sc = new Scanner(System.in); 
        System.out.println("Choose a number 1-7");
        int day = sc.nextInt(); 
        switch(day){
            case 1: 
                System.out.println("Sun");
                break; 
            case 2: 
                System.out.println("Mon");
                break; 
            case 3: 
                System.out.println("Tues");
                break; 
            case 4: 
                System.out.println("Wed");
                break; 
            case 5: 
                System.out.println("Thurs");
                break; 
            case 6: 
                System.out.println("Fri");
                break; 
            case 7: 
                System.out.println("Sat");
                break; 
            default: 
                System.out.println("Invalid input");
        }

        // switch/case grades 
        Scanner sc2 = new Scanner(System.in); 
        System.out.println("What was your grade percentage? (round to nearest 10)");
        int grade = sc2.nextInt(); 
        switch (grade) {
            case 100: 
            case 90:
                System.out.println("A");
                break;
            case 80:
                System.out.println("B");
                break;
            case 70:
                System.out.println("C");
                break;
            case 60:
                System.out.println("D");
                break;
            case 50:
            case 40: 
            case 30: 
            case 20: 
            case 10: 
            case 0: 
                System.out.println("F");
                break; 
            default: 
                System.out.println("Invalid input");
        } 

        // switch/case drinking age  
        Scanner sc3 = new Scanner(System.in); 
        System.out.println("What is your age? (round to nearest 10)");
        int age = sc3 .nextInt(); 
        switch (age) {
            case 0: 
            case 10:
                System.out.println("You can't drink");
                break;
            case 20:
                System.out.println("Maybe you can drink");
                break;
            case 30:
            case 40: 
            case 50: 
            case 60: 
            case 70: 
            case 80: 
            case 90: 
                System.out.println("You can drink");
                break; 
            default: 
                System.out.println("Invalid input");
        
        }        


        // shorthand math 
        int var1 = 10; 
        System.out.println("Starting Value: " + var1); 
        var1 += 5; 
        System.out.println("adding 5: " + var1);

        int var2 = 100; 
        System.out.println("Starting Value: " + var2);
        var2 += 25; 
        System.out.println("Add 25: " + var2);
        var2 -= 15; 
        System.out.println("Subtract 15: " + var2);
        var2 /= 10; 
        System.out.println("Divide by 10: " + var2);
        var2 %= 2; 
        System.out.println("Mod 2: " + var2);


        // ternary operator 
        int var3 = 2; 
        String result = (var3 > 2) ? ("greater than 2") : ("not greater than 2"); 
        System.out.println(result);

        // ternary operator for drinking age 
        int age2 = 21; 
        String drink = (age2 >= 21) ? ("you can drink") : ("you can't drink"); 
        System.out.println(drink);

    }
    
}
