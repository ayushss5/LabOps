package labops;
public class Equipment{
      private final int equipmentId;
      private String equipmentName;
      private String category;
      private static int totalEquipment;

      public int getID(){
         return equipmentId;
      }
      public String getName(){
         return equipmentName;
      }
      public void setName(String name){
         equipmentName = name;
      }
      public String getCat(){
         return category;
      }
      public void setCat(String cat){
         category = cat;
      }
      public static int getTotal(){
         return totalEquipment;
      }
     
     Equipment(int equipmentId, String equipmentName, String category){
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.category = category;
        totalEquipment++;
     }
     void displayDetails(){
        System.out.println("Equipment ID:"+ equipmentId);
        System.out.println("Equipment Name:"+equipmentName);
        System.out.println("Category:"+category);
     }
}
