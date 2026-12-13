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
         if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Invalid name");
         }
         equipmentName = name;
      }
      public String getCat(){
         return category;
      }
      public void setCat(String cat){
         if(cat==null || cat.isBlank()){
            throw new IllegalArgumentException();
         }
         category = cat;
      }
      public static int getTotal(){
         return totalEquipment;
      }
     
     Equipment(int equipmentId, String equipmentName, String category){
      if(equipmentId<=0){
         throw new IllegalArgumentException("Invalid equipmentID");
      }
      if(equipmentName==null || equipmentName.isBlank()){
         throw new IllegalArgumentException("Invalid equipmentName");

      }
      if(category==null || category.isBlank()){
         throw new IllegalArgumentException("Invalid equipmentCategory");

      }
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
