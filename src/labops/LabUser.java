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
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Invalid Name");
        }
        this.name = name;
    }
    LabUser(int userId, String name, String department){
        if(userId<=0){
            throw new IllegalArgumentException("Invalid User ID");
        }
        if(department==null || department.isBlank()){
            throw new IllegalArgumentException("Invalid department");

        }
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Invalid Name");
        }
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
