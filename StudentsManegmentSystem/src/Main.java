import Helpers.StudentHelper;
import Student.Student;

import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        int studentsSize =0;
        while(true) {
            System.out.print("Enter Numbers of Students: ");
             studentsSize = scanner.nextInt();
            if (studentsSize > 0) {
                break;
            }
            else
                System.out.println("number must be positive and greater than zero, try again");
        }
        Student [] students= new Student[studentsSize];
        int i=0;
        while( i < studentsSize){
            System.out.print("\nEnter Id of Student "+(i+1)+": ");
            int id= scanner.nextInt();
            String name="";
            double scienceGrade=0.0;
            if(StudentHelper.StudentMenuHelper.IsIdExists(id, students,i)){
                System.out.println("ID is already used and must be unique");
            }
            else{
                System.out.print("Enter Name of Student "+(i+1)+": ");
                 name= scanner.next();
                 Student student= new Student(id, name);
                StudentHelper.StudentMenuHelper.ReadStudentMathGrade(student,scanner);
                StudentHelper.StudentMenuHelper.ReadStudentScienceGrade(student,scanner);
                    students[i]=student;
                    i++;
            }
        }

               loop: while (true) {

                   StudentHelper.StudentMenuHelper.DisplayMenu();
                    System.out.println("Please, Select option Number");
                    int option = scanner.nextInt();
                    switch (option) {
                        case 1 -> StudentHelper.StudentMenuHelper.DisplayAll(students);
                        case 2 ->{
                            System.out.print("Enter the student id: ");
                            int id = scanner.nextInt();
                            StudentHelper.StudentMenuHelper.SearchById(id,students);
                        }
                        case 3 -> {
                            System.out.print("Enter the student id: ");
                            int id = scanner.nextInt();
                            StudentHelper.StudentMenuHelper.UpdateGrades(id,students,scanner);
                        }
                        case 4 -> StudentHelper.StudentMenuHelper.HighestAverage(students);
                        case 5 -> StudentHelper.StudentMenuHelper.GetPassedStudents(students);
                        case 6 -> StudentHelper.StudentMenuHelper.GetTotalPassedAndFailedStudents(students);
                        case 7 -> StudentHelper.StudentMenuHelper.SortHighestToLowestAverage(students);
                        case 0 -> {System.out.println("Thank you for using our system.");
                            break loop;}
                        default -> System.out.println("Invalid option");
                    }
                }

    }
}