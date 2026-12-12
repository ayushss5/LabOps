package labops;

public class LabUser {
    private final int userId;
    private String name;
    private final String department;
    public String getName(){
        return name;
    }
    public int getID(){
        return userId;
    }
    public String getDepartment(){
        return department;
    }
    public void setName(String name){
        this.name = name;
    }
    LabUser(int userId, String name, String department){
        this.userId = userId;
        this.name = name;
        this.department = department;
    }
    void displayDetails(){
        System.out.println("User ID:" + userId);
        System.out.println("Name:" + name);
        System.out.println("Department:" + department);
    }
}
