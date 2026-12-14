package labops;

public class LabAssistant extends LabUser{
   private String assignedLab;
   public String getAssignedLab(){
    return assignedLab;
   }
   public void setAssignedLab(String assignedLab){
    if(assignedLab==null || assignedLab.isBlank()){
        throw new IllegalArgumentException();
    }
    this.assignedLab = assignedLab;
   }
   LabAssistant(int userID, String name, String department, String assignedLab){
    super(userID, name, department);
    if(assignedLab==null || assignedLab.isBlank()){
        throw new IllegalArgumentException();
    }
    this.assignedLab = assignedLab;
   }

}
