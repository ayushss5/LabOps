package labops;

public class Student extends LabUser{
    private int semester;
    public int getSemester(){
        return semester;
    }
    public void setSemester(int sem){
        if(sem<=0 || sem>=9){
            throw new IllegalArgumentException();
        }
        semester = sem;
    }
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Semester:"+semester);
    }
    Student(int userID, String name, String department, int semester){
        super(userID,name,department);
        if(semester<=0 || semester>=9){
            throw new IllegalArgumentException();
        }
        this.semester = semester;
    }
}