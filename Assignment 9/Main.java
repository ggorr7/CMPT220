// I apologize for the confusion... 
// this could very well actually be assignment 8
// I was thrown off with the PDF being titled Assignment 6 
// and opted to call assignment 9 assignment 8 as it corresponded 
// to what we were doing in class when assignment 8 was due 

//here's the imports you will need to start, and i've left some code with some blanks for you to figure out 

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
    
        //do you need something to start?
        List<String> students = new ArrayList<>();
        List<Double> gpa = new ArrayList<>();

        File inputfile = new File("/Users/ggorreck/Desktop/sd1/assignment 9/file.txt");

        try {
            Scanner input = new Scanner(inputfile);
            while(input.hasNext()){
                //what do we do at every line of the file?
                String name = input.nextLine(); 
                students.add(name); 
                
                if (input.hasNext()) {
                    Double grade = Double.parseDouble(input.nextLine());
                    gpa.add(grade);
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        // question 3
        System.out.println("Students with > 3,5 GPA:"); 
        for (int i = 0; i < students.size(); i++) {
            if (gpa.get(i) > 3.5) {
                System.out.println(students.get(i));
            }
        }

        // question 4
        System.out.println("Number of Students: " + students.size()); 

    }
}

// reflection: 
// completing this assignment, I learned how to make multiple lists from one text file
// I also learned how to work with matching indices of corresponding lists 
