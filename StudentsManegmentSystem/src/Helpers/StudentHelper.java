package Helpers;

import Student.Student;

import java.util.Scanner;

public abstract class StudentHelper {

    public static class StudentMenuHelper {
        public static void ReadStudentMathGrade(Student student, Scanner scanner){
            while(true) {
                System.out.print("Enter Math Grade: ");
                double mathGrade = scanner.nextDouble();
                student.SetMathGrade(mathGrade);
                if (student.GetStudentMathGrade() != mathGrade) {

                    System.out.print("Grades must be between 0 and 100, try again\n");
                }
                else break;
            }
        }
        public static void ReadStudentScienceGrade(Student student, Scanner scanner) {
            while (true) {
                System.out.print("Enter Science Grade: ");
                double scienceGrade = scanner.nextDouble();
                student.SetScienceGrade(scienceGrade);
                if (student.GetStudentScienceGrade() != scienceGrade) {

                    System.out.print("Grades must be between 0 and 100, try again\n");
                } else break;
            }
        }
        public static void DisplayInfo(Student student){
            System.out.println("student Id is: " + student.GetStudentId());
            System.out.println("student Name is: " + student.GetStudentName());
            System.out.println("student Math Grade is: " + student.GetStudentMathGrade());
            System.out.println("student Science Grade is: " + student.GetStudentScienceGrade());
            System.out.println("student Average Grades are: " + student.GetStudentAverage());
            System.out.println("student Status is: " + student.GetStudentStatus());
        }
        public static void DisplayAll(Student [] students) {
            System.out.println("Number of registered students are: " + Student.GetStudentCount());
            System.out.println("======================================" );
            for (int i = 0; i < students.length; i++) {
                DisplayInfo(students[i]);
                System.out.println("======================================" );
            }
        }
        public static Student FindStudentById(int id, Student [] students){
            Student student=null;
            for(int i=0;i<students.length;i++){
                if(students[i].GetStudentId()==id){
                    student=students[i];
                    break;
                }
            }
            return student;
        }
        public static void SearchById(int id, Student [] students) {
            Student student=FindStudentById(id,students);
            if( student !=null){
                DisplayInfo(student);
            }
            else
                System.out.println("Student not found." );
        }
        public static void UpdateGrades(int id,Student[] students,Scanner scanner) {
            Student student=FindStudentById(id,students);
            if( student !=null){
                ReadStudentMathGrade(student,scanner);
                ReadStudentScienceGrade(student,scanner);
            }
            else
                System.out.println("Student not found." );
        }
        public static void HighestAverage(Student[] students) {
            if(students != null) {
                Student maxStudent = null;
                double maxAverage = -1;
                double studentAverage = 0;
                for (int i = 0; i < students.length; i++) {
                    studentAverage = students[i].GetStudentAverage();
                    if (maxAverage < studentAverage) {
                        maxAverage = studentAverage;
                        maxStudent = students[i];
                    }
                }
                if (maxStudent != null)
                    DisplayInfo(maxStudent);
                else
                    System.out.println("No student found");
            }
        }

        public static void GetPassedStudents(Student[] students) {
            boolean isAnyStudentPass= false;
            if(students != null) {
                for (int i = 0; i < students.length; i++) {
                    if (students[i].GetStudentAverage()>=60){
                        isAnyStudentPass=true;
                        DisplayInfo(students[i]);
                        System.out.println("======================================" );
                    }
                }
                if (!isAnyStudentPass)
                    System.out.println("No students passed");
            }
        }
        public static void GetTotalPassedAndFailedStudents(Student[] students) {
            if (students != null) {
                int totalPassed = 0;
                int totalFailed = 0;
                for (int i = 0; i < students.length; i++) {
                    if (students[i].GetStudentStatus().equals("Pass")) {
                        totalPassed++;
                    } else if (students[i].GetStudentStatus().equals("Fail")) {
                        totalFailed++;
                    }
                }
                System.out.println("Number of passed students are: " + totalPassed);
                System.out.println("Number of Failed students are: " + totalFailed);
            }
        }
        public static void SortHighestToLowestAverage(Student[] students) {
            SortHighestToLowestAverage(students,0,students.length-1);
        }
        public static void SortHighestToLowestAverage(Student[] students, int left, int right) {
            if(students != null) {
                if (left < right) {
                    int mid = left + (right - left) / 2;
                    SortHighestToLowestAverage(students, left, mid);
                    SortHighestToLowestAverage(students, mid + 1, right);
                    Merge(students, left, mid, right);
                }
            }
        }

        public static void Merge(Student[] students, int left, int mid, int right) {

            int n1 = mid - left + 1;
            int n2 = right - mid;

            Student[] L = new Student[n1];
            Student[] R = new Student[n2];
            for (int i = 0; i < n1; i++)
                L[i] = students[left + i];

            for (int j = 0; j < n2; j++)
                R[j] = students[mid + 1 + j];

            int i = 0, j = 0, k = left;

            while (i < n1 && j < n2) {
                if (L[i].GetStudentAverage() >= R[j].GetStudentAverage() ) {
                    students[k++] = L[i++];
                } else {
                    students[k++] = R[j++];
                }
            }

            while (i < n1) {
                students[k++] = L[i++];
            }

            while (j < n2) {
                students[k++] = R[j++];
            }
        }
        public static boolean IsIdExists(int id,Student[] students,int size) {
            for (int i = 0; i < size; i++) {
                if (students[i].GetStudentId() == id) {
                    return true;
                }
            }
            return false;
        }
        public static void DisplayMenu(){
            System.out.println("========= Menu =========");
            System.out.println("1. Display all");
            System.out.println("2. Search by ID");
            System.out.println("3. Update grades");
            System.out.println("4. Highest average");
            System.out.println("5. Display passed students");
            System.out.println("6. Pass/fail totals");
            System.out.println("7. Sort from highest to lowest average");
            System.out.println("0. Exit");
            System.out.println("=======================");
        }
    }
}