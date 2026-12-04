package Student;

public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;
    public Student(int id, String name) {
        this(id, name,0.0,0.0);
    }
    public Student(int id, String name, double mathGrade, double scienceGrade){
         this.id=id;
         this.name=name;
        SetMathGrade(mathGrade);
        SetScienceGrade(scienceGrade);
         studentCount++;
    }
    public void SetMathGrade(double mathGrade){
        if(mathGrade>=0 && mathGrade<=100)
         this.mathGrade=mathGrade;
        else
            System.out.println("invalid value");
    }
    public void SetScienceGrade(double scienceGrade){
        if(scienceGrade>=0 && scienceGrade<=100)
         this.scienceGrade=scienceGrade;
       else
           System.out.println("invalid value");
    }
    public static int GetStudentCount(){
        return studentCount;
    }
    public int GetStudentId(){
        return id;
    }
    public String GetStudentName(){
        return name;
    }
    public double GetStudentMathGrade(){
        return mathGrade;
    }
    public double GetStudentScienceGrade(){
        return scienceGrade;
    }
    public double GetStudentAverage(){
        return (mathGrade+scienceGrade)/2;
    }
    public String GetStudentStatus(){
        if(GetStudentAverage()>=60){
           return  "Pass";
        }
        else
           return "Fail";
    }
}
